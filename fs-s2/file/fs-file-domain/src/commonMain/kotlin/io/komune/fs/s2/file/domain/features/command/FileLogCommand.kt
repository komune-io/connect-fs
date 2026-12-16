package io.komune.fs.s2.file.domain.features.command

import f2.dsl.fnc.F2Function
import io.komune.fs.s2.file.domain.automate.FileId
import kotlinx.serialization.Serializable
import s2.dsl.automate.S2Command

typealias FileLogFunction = F2Function<FileLogCommand, FileLoggedEvent>

@Serializable
data class FileLogCommand(
    override val id: FileId,
    val path: String,
    val hash: String,
    val metadata: Map<String, String>
): S2Command<FileId>
