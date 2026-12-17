// Driver for the Quay corpus: exercises the copied Quay sources and prints a deterministic transcript.
// The same file runs on the JVM in CI; the two transcripts must be identical.
package quaycorpus

import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.yield
import kotlinx.serialization.json.JsonPrimitive
import quay.data.download.DOWNLOAD_RETRY_DELAYS_MS
import quay.data.download.DownloadGate
import quay.data.download.DownloadHttpException
import quay.data.download.DownloadOrder
import quay.data.download.DownloadTicket
import quay.data.download.Hls
import quay.data.download.LocalNames
import quay.data.download.isSafeFileName
import quay.data.download.nextDownload
import quay.data.download.resolveUrl
import quay.data.download.retryTransient
import quay.data.model.DataResult
import quay.data.model.EpisodeId
import quay.data.model.EpisodeProgressRef
import quay.data.model.EpisodeRef
import quay.data.model.LocalizedText
import quay.data.model.ProfileId
import quay.data.model.QuayError
import quay.data.model.TitleId
import quay.data.model.TitleKind
import quay.data.model.VideoState
import quay.data.model.formatDownloadSpeed
import quay.data.model.progressSlotId
import quay.data.model.resolveNextEpisodePivot
import quay.data.model.resolvePlayablePivot
import quay.data.model.smartDownloadPlan
import quay.data.model.syncOperationId
import quay.player.PlaybackPhase
import quay.player.playbackStatus
import quay.ui.i18n.LanguageMapping
import quay.ui.shared.IoDispatcher
import quay.ui.shared.pairing.QrCode
import quay.ui.shared.tv.webOrigin
import quay.ui.shared.pairing.TvPairing
import quay.ui.shared.pairing.TvPairingApi
import quay.ui.shared.pairing.TvPairingRunner
import quay.ui.shared.pairing.isCompletePairingCode
import quay.ui.shared.pairing.typedPairingCode
import quay.api.generated.models.PairingDTO
import quay.api.generated.models.PairingPollDTO
import quay.api.generated.models.SessionDTO
import quay.data.db.SelectProcessingForTitle
import quay.data.model.latestBySlot
import quay.data.model.ProcessingStage
import kotlin.time.Duration.Companion.milliseconds

private var failures = 0

private fun section(name: String) = println("== $name")

private inline fun step(name: String, block: () -> Any?) {
    val result = try {
        block().toString()
    } catch (e: Throwable) {
        failures++
        "THREW ${e::class.simpleName}: ${e.message}"
    }
    println("$name: $result")
}

private val MASTER = """
    #EXTM3U
    #EXT-X-MEDIA:TYPE=AUDIO,GROUP-ID="aud",NAME="English",URI="audio/en.m3u8"
    #EXT-X-MEDIA:TYPE=SUBTITLES,GROUP-ID="subs",NAME="Deutsch",URI="subs/de.m3u8"
    #EXT-X-STREAM-INF:BANDWIDTH=5000000,AVERAGE-BANDWIDTH=4200000,AUDIO="aud",SUBTITLES="subs",CODECS="avc1.640028,mp4a.40.2"
    video/1080p.m3u8
    #EXT-X-STREAM-INF:BANDWIDTH=1500000,AUDIO="aud"
    video/480p.m3u8?token=abc
""".trimIndent()

private val MEDIA = """
    #EXTM3U
    #EXT-X-TARGETDURATION:6
    #EXT-X-MAP:URI="init.mp4"
    #EXTINF:6.006,
    seg-0.m4s
    #EXTINF:5.5,
    seg-1.m4s
    #EXTINF:2.25,
    ../other/seg-2.m4s
    #EXT-X-ENDLIST
""".trimIndent()

private fun qrSummary(text: String): String {
    val code = QrCode.encode(text) ?: return "null"
    var dark = 0
    var hash = 17L
    for (y in 0 until code.size) for (x in 0 until code.size) {
        val bit = code[x, y]
        if (bit) dark++
        hash = hash * 31 + (if (bit) 1 else 0) + x * 7 + y
        hash = hash and 0xFFFFFFFFFFFFL
    }
    return "v${code.version} m${code.mask} size=${code.size} dark=$dark hash=$hash"
}

private fun qrRow(code: QrCode, y: Int) = (0 until code.size).joinToString("") { if (code[it, y]) "#" else "." }

private fun eps() = listOf(
    EpisodeRef("e3", 1, 3, "v3"),
    EpisodeRef("e1", 1, 1, "v1"),
    EpisodeRef("e2", 1, 2, null),
    EpisodeRef("e4", 2, 1, "v4"),
    EpisodeRef("e5", 2, 2, "v5"),
)

suspend fun main() {
    section("models")
    step("titleId") { TitleId("t-1") }
    step("titleId.value") { TitleId("t-1").value }
    step("ids equal") { EpisodeId("a") == EpisodeId("a") }
    step("localized de") { LocalizedText(de = "Hallo", en = "Hello").resolve("de-AT") }
    step("localized blank") { LocalizedText(de = " ", en = "Hello").resolve("de") }
    step("localized fallback") { LocalizedText().resolve("en", fallback = "Original") }
    step("titleKinds") { TitleKind.entries.joinToString { "${it.name}=${it.wireValue}" } }
    step("videoStates") { VideoState.entries.map { it.ordinal to it.wireValue } }
    step("dataResult") {
        val results: List<DataResult<Int>> = listOf(
            DataResult.Success(4),
            DataResult.Failure(QuayError.Offline),
            DataResult.Failure(QuayError.Problem(409, "Conflict", null)),
        )
        results.joinToString { r ->
            when (r) {
                is DataResult.Success -> "ok ${r.value * 2}"
                is DataResult.Failure -> when (val e = r.error) {
                    QuayError.Offline -> "offline"
                    QuayError.Unauthorized -> "unauthorized"
                    QuayError.NotFound -> "notfound"
                    is QuayError.Conflict -> "conflict ${e.detail}"
                    is QuayError.Problem -> "problem ${e.status} ${e.title} ${e.detail}"
                    is QuayError.Unexpected -> "unexpected ${e.cause.message}"
                }
            }
        }
    }
    step("dataObject toString") { QuayError.Offline.toString() }
    step("problem toString") { QuayError.Problem(500, "Boom", "d") }

    section("episodes")
    val progress = mapOf(
        "e1" to EpisodeProgressRef("e1", watched = true, positionSeconds = 1300.0),
        "e2" to EpisodeProgressRef("e2", watched = false, positionSeconds = 30.5, updatedAt = "2026-01-01"),
    )
    step("pivot") { resolveNextEpisodePivot(eps(), progress) }
    step("playable") { resolvePlayablePivot(eps(), progress) }
    step("pivot empty") { resolveNextEpisodePivot(emptyList(), emptyMap()) }
    step("plan") { smartDownloadPlan(eps(), "e3", setOf("v1", "v2", "v3")) }
    step("plan window 2") { smartDownloadPlan(eps(), "e2", emptySet(), windowSize = 2) }
    for (speed in listOf(0L, 999L, 1_536L, 5_242_880L, 3_221_225_472L)) step("speed $speed") { formatDownloadSpeed(speed) }

    section("ids")
    step("slot") { progressSlotId(ProfileId(" P1 "), TitleId("T1"), EpisodeId("E1")) }
    step("slot no episode") { progressSlotId(ProfileId("p1"), TitleId("t1"), null) }
    step("syncOp") {
        syncOperationId(
            "q", 7, 2, "PUT", "progress", " ROW ",
            mapOf("b" to JsonPrimitive(1), "a" to JsonPrimitive("x\"y")),
        )
    }
    step("syncOp null") { syncOperationId("q", null, 0, "DELETE", "t", "r", null) }

    section("hls")
    step("isMaster") { Hls.isMaster(MASTER) to Hls.isMaster(MEDIA) }
    step("master") { Hls.parseMaster(MASTER) }
    step("media") { Hls.parseMedia(MEDIA) }
    step("media ends") { Hls.parseMedia(MEDIA).segments.map { it.endSeconds } }
    step("attribute") { Hls.attribute("#EXT-X-STREAM-INF:BANDWIDTH=1,CODECS=\"a,b\"", "CODECS") }
    step("rewrite") { Hls.rewrite(MEDIA) { if (it.startsWith("..")) null else "local/$it" } }
    step("resolve rel") { resolveUrl("https://cdn.example/a/b/master.m3u8?x=1", "../c/d.m3u8") }
    step("resolve abs path") { resolveUrl("https://cdn.example/a/b/master.m3u8", "/root.m3u8") }
    step("resolve abs url") { resolveUrl("https://cdn.example/a/master.m3u8", "http://other/x.ts") }
    step("safe names") { listOf("seg-1.m4s", ".hidden", "a/b", "x.part", "").map(::isSafeFileName) }
    step("local names") {
        val names = LocalNames(setOf("index.m3u8"))
        listOf(
            names.nameFor("https://h/a/seg.m4s"),
            names.nameFor("https://h/b/seg.m4s"),
            names.nameFor("https://h/a/seg.m4s"),
            names.nameFor("https://h/index.m3u8"),
            names.nameFor("https://h/x/?q", key = "k"),
        )
    }

    section("downloads")
    step("order codec") { DownloadOrder("show", 2, 5).let { DownloadOrder.decode(it.encode()) == it } }
    step("order bad") { DownloadOrder.decode("show\nx\n1") }
    step("next") {
        val waiting = listOf(
            DownloadTicket(DownloadOrder("a", 1, 2), 0),
            DownloadTicket(DownloadOrder("b", 1, 1), 1),
            DownloadTicket(DownloadOrder("a", 1, 1), 2),
        )
        nextDownload(waiting, mapOf("a" to 5L))?.order
    }
    step("http exc") { listOf(404, 429, 503).map { DownloadHttpException(it).let { e -> "${e.message}:${e.transient}" } } }
    step("retry delays") { DOWNLOAD_RETRY_DELAYS_MS.sum() }
    var tries = 0
    val retried = try {
        retryTransient({ it is DownloadHttpException && it.transient }, listOf(1L, 1L, 1L)) {
            tries++
            if (tries < 3) throw DownloadHttpException(503)
            "ok after $tries"
        }
    } catch (e: Exception) {
        failures++
        "THREW $e"
    }
    println("retry result: $retried")
    val notRetried = try {
        retryTransient({ it is DownloadHttpException && it.transient }, listOf(1L)) { throw DownloadHttpException(404) }
    } catch (e: DownloadHttpException) {
        "rethrown ${e.status}"
    }
    println("retry permanent: $notRetried")

    section("gate")
    val gate = DownloadGate()
    val log = mutableListOf<String>()
    coroutineScope {
        val release = CompletableDeferred<Unit>()
        val first = async(start = CoroutineStart.UNDISPATCHED) {
            gate.exclusive(DownloadOrder("show", 1, 2)) {
                log += "start s1e2"
                release.await()
                log += "end s1e2"
                12
            }
        }
        val second = async(start = CoroutineStart.UNDISPATCHED) {
            gate.exclusive(DownloadOrder("show", 1, 1)) { log += "run s1e1"; 11 }
        }
        val third = async(start = CoroutineStart.UNDISPATCHED) {
            gate.exclusive(DownloadOrder("other")) { log += "run other"; 0 }
        }
        yield()
        log += "releasing"
        release.complete(Unit)
        println("gate results: ${listOf(first.await(), second.await(), third.await())}")
    }
    println("gate log: $log")
    val hold = gate.holdForStream()
    println("streams held: ${gate.activeStreams.value}")
    coroutineScope {
        val waiter = async(start = CoroutineStart.UNDISPATCHED) { gate.awaitNoStream() }
        launch { hold.release(); hold.release() }
        println("waited: ${waiter.await()} streams: ${gate.activeStreams.first()}")
    }
    println("no stream: ${gate.awaitNoStream()}")
    println("io dispatcher set: ${IoDispatcher.toString().isNotEmpty()}")

    section("player")
    for (flags in 0 until 32) {
        val s = playbackStatus(
            opening = flags and 1 != 0,
            failed = flags and 2 != 0,
            ended = flags and 4 != 0,
            buffering = flags and 8 != 0,
            playWhenReady = flags and 16 != 0,
            positionMs = flags * 1000L,
            durationMs = 31_000L,
        )
        println("$flags: ${s.phase} playing=${s.playing} pause=${s.showsPause} ctl=${s.controllable} onPlay=${s.onPlay}")
    }
    step("suppressed") { playbackStatus(false, false, false, false, true, 0, 0, suppressed = true).phase }
    step("phases") { PlaybackPhase.entries.size }

    section("language")
    for ((sel, sys) in listOf(null to "de-AT", "en" to "de-DE", null to "zh-Hant-TW", "de-at" to "en", null to "fr-FR", "xx" to "pt_BR")) {
        step("resolve $sel/$sys") { LanguageMapping.resolve(sel, sys) }
    }
    step("canonical") { listOf("EN", "de_at", "zh-hant", "", "klingon").map { LanguageMapping.canonicalTag(it) } }
    step("offered") { LanguageMapping.offered.size }

    section("links")
    for (u in listOf("https://Example.com/path", "http://a.b:8080?x", "ftp://x", "https://user@host/", "HTTP://X.Y")) {
        step("origin $u") { webOrigin(u) }
    }

    section("qr")
    for (t in listOf("", "A", "quay://pair/ABCD-1234", "https://quay.example/tv?code=" + "Z".repeat(60), "x".repeat(300), "y".repeat(3000))) {
        step("qr ${t.length}") { qrSummary(t) }
    }
    QrCode.encode("HELLO")?.let { code -> for (y in 0 until code.size) println(qrRow(code, y)) }

    section("processing")
    step("latest") {
        listOf(
            SelectProcessingForTitle("1", "e1", VideoState.FAILED, "encoding", 0.4, "2026-01-01"),
            SelectProcessingForTitle("2", "e1", VideoState.PACKAGING, "packaging", 1.7, "2026-01-02"),
            SelectProcessingForTitle("3", null, VideoState.UPLOADING, null, null, "2026-01-01"),
            SelectProcessingForTitle("4", "e2", VideoState.QUEUED, "teleporting", -1.0, "2026-01-03"),
        ).latestBySlot().entries.joinToString { "${it.key}=${it.value.state}/${it.value.stage}/${it.value.progress}" }
    }
    step("stage wire") { listOf(null, "probing", "nope").map { ProcessingStage.fromWire(it) } }

    section("pairing")
    for (input in listOf("abcd e", "o0i1-abcd-2345-xyz", "", "ABCDEFGH")) {
        step("typed '$input'") { typedPairingCode(input).let { it + " complete=" + isCompletePairingCode(it) } }
    }
    val pairingLog = mutableListOf<String>()
    lateinit var pairing: TvPairing
    val api = object : TvPairingApi {
        var starts = 0
        var polls = 0
        override suspend fun start(): PairingDTO {
            starts++
            pairingLog += "start#$starts state=${pairing.state.value}"
            if (starts == 1) throw IllegalStateException("offline")
            return PairingDTO("CODE-$starts", "later", 0, "poll-$starts", "https://quay.example/pair")
        }
        override suspend fun poll(pollToken: String): PairingPollDTO {
            polls++
            pairingLog += "poll#$polls $pollToken state=${pairing.state.value}"
            return when (polls) {
                1 -> PairingPollDTO(PairingPollDTO.Status.PENDING)
                2 -> PairingPollDTO(PairingPollDTO.Status.DENIED)
                else -> PairingPollDTO(PairingPollDTO.Status.APPROVED, SessionDTO("p1", "tok"))
            }
        }
    }
    pairing = TvPairing(api, retryDelay = 5.milliseconds)
    val session = pairing.awaitSession()
    pairingLog.forEach(::println)
    println("session: $session final=${pairing.state.value}")
    coroutineScope {
        val runner = TvPairingRunner(this)
        val finished = mutableListOf<String>()
        val p1 = runner.pair("https://a", { api }) { origin, s -> finished += "$origin:${s.token}"; true }
        val p2 = runner.pair("https://a", { error("must reuse") }) { _, _ -> true }
        println("runner reuses: ${p1 === p2}")
        launch { p1.state.first { it.signingIn }; println("runner signing in: ${p1.state.value.code}") }
        yield()
        println("runner finished later: $finished")
    }

    println("== done failures=$failures")
}
