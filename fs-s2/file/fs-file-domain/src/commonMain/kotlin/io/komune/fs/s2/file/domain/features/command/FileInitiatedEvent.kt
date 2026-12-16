package io.komune.fs.s2.file.domain.features.command

import io.komune.fs.s2.file.domain.automate.FileId
import io.komune.fs.s2.file.domain.model.FilePath
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("FileInitiatedEvent")
data class FileInitiatedEvent(
    val id: FileId,
    val path: FilePath,
    val url: String,
    val hash: String,
    val metadata: Map<String, String>,
    val time: Long
): FileEvent {
    override fun s2Id(): FileId = id
}
