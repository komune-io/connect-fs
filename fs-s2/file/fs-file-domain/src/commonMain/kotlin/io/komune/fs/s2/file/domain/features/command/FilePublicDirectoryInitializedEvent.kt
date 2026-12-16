package io.komune.fs.s2.file.domain.features.command

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * @d2 event
 * @parent [FileInitPublicDirectoryFunction]
 */
@Serializable
@SerialName("FilePublicDirectoryInitializedEvent")
data class FilePublicDirectoryInitializedEvent(
    val path: String
)
