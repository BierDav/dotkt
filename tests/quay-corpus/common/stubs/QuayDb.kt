// Stand-in for the SQLDelight-generated query row VideoProcessing reads.
package quay.data.db

import quay.data.model.VideoState

data class SelectProcessingForTitle(
    val id: String,
    val episode_id: String?,
    val state: VideoState,
    val stage: String?,
    val progress: Double?,
    val created_at: String,
)
