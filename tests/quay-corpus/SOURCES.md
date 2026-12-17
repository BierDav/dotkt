# Quay corpus sources

`common/` is copied unchanged from BierDav/quay `client/` at commit 55f5b5c4a1079d11f4d33e14f0a5ddd59e83ef45:

| corpus file | quay path |
|---|---|
| quay/data/model/{Types,DataResult,EpisodePivot,ProgressSlotId,VideoProcessing}.kt | core/data/src/commonMain/kotlin/... |
| quay/data/download/{DownloadOrder,Hls,DownloadRetry,DownloadGate}.kt | core/data/src/commonMain/kotlin/... |
| quay/player/PlaybackStatus.kt | core/player/src/commonMain/kotlin/... |
| quay/ui/i18n/AppLanguage.kt | core/ui/src/commonMain/kotlin/... |
| quay/ui/shared/pairing/{QrCode,TvPairing}.kt, quay/ui/shared/tv/ExternalLinks.kt, quay/ui/shared/IoDispatcher.kt | ui/shared/src/commonMain/kotlin/... |

`common/stubs/` stands in for the kotlinx.serialization annotations and `JsonPrimitive` until the real port lands.
`clr/` holds the `actual`s and the driver (`Main.kt`), whose transcript CI diffs against the JVM.

`common/stubs/QuayApi.kt`, `QuayModels.kt` and `QuayDb.kt` stand in for the OpenAPI-generated Ktor SDK and the
SQLDelight row `TvPairing`/`VideoProcessing` reference (shapes from `api/openapi.yaml`).
