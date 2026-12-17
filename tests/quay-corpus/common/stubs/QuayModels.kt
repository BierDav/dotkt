package quay.api.generated.models

data class StartPairingInputBody(val deviceName: String)
data class PollPairingInputBody(val pollToken: String)
data class PairingDTO(
    val code: String,
    val expiresAt: String,
    val interval: Long,
    val pollToken: String,
    val verificationUrl: String,
)
data class SessionDTO(val profile: String, val token: String)
data class PairingPollDTO(val status: Status, val session: SessionDTO? = null) {
    enum class Status { PENDING, APPROVED, DENIED, EXPIRED }
}
