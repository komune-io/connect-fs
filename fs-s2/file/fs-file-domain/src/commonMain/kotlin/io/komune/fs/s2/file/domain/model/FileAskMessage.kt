package io.komune.fs.s2.file.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class FileAskMessage(
    override val content: String,
    override val type: String
): FileAskMessageDTO
