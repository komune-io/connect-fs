package io.komune.fs.s2.file.domain.features.command

import io.komune.fs.s2.file.domain.automate.FileId
import kotlinx.serialization.Serializable
import s2.dsl.automate.S2Command

@Serializable
data class FileDeleteByIdCommand(
    override val id: FileId
): S2Command<FileId>
