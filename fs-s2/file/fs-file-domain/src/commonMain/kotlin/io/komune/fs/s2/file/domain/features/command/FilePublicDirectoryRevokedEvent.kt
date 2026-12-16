package io.komune.fs.s2.file.domain.features.command

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Result of the file revoke public directory command.
 * @d2 event
 * @parent [FileRevokePublicDirectoryFunction]
 */
@Serializable
@SerialName("FilePublicDirectoryRevokedEvent")
data class FilePublicDirectoryRevokedEvent(
    val path: String
)
