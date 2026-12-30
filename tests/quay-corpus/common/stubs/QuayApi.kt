// Stand-ins for the OpenAPI-generated Ktor SDK (quay.api.generated) that TvPairing touches; shapes follow
// api/openapi.yaml. The client itself is never reached by the driver (it uses a fake TvPairingApi).
package quay.api

import quay.api.generated.models.PairingDTO
import quay.api.generated.models.PairingPollDTO
import quay.api.generated.models.PollPairingInputBody
import quay.api.generated.models.StartPairingInputBody

fun interface TokenProvider {
    fun currentToken(): String?
}

class HttpResponse<T>(val success: Boolean, val status: Int, private val value: T?) {
    suspend fun body(): T = value ?: error("no body")
}

class AuthApi {
    suspend fun startPairing(body: StartPairingInputBody): HttpResponse<PairingDTO> = HttpResponse(false, 503, null)
    suspend fun pollPairing(body: PollPairingInputBody): HttpResponse<PairingPollDTO> = HttpResponse(false, 503, null)
}

class QuayApiClient(baseUrl: String, tokenProvider: TokenProvider) {
    val auth: AuthApi = AuthApi()
    fun close() {}
}
