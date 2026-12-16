package io.komune.fs.s2.file.domain.features.command

import io.komune.fs.s2.file.domain.automate.FileId
import io.komune.fs.s2.file.domain.model.FilePath
import kotlinx.serialization.Serializable

@Serializable
data class FileDeletedEvent(
    /**
     * Identifier of the deleted file.
     */
    val id: FileId,

    /**
     * Path of the deleted file.
     */
    val path: FilePath
): FileEvent {
    override fun s2Id() = id
}
