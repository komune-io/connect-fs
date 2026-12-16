package io.komune.fs.s2.file.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class FileAskMetadata(
    override val targetedFiles: List<String>
): FileAskMetadataDTO
