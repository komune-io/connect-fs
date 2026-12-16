package io.komune.fs.s2.file.domain.features.command

import f2.dsl.fnc.F2Function
import kotlinx.serialization.Serializable

/**
 * Delete all files matching a given path.
 * @d2 function
 * @parent [io.komune.fs.s2.file.domain.D2FilePage]
 * @order 20
 */
typealias FileDeleteFunction = F2Function<FileDeleteCommand, FileDeletedEvents>

/**
 * @d2 command
 * @parent [FileDeleteFunction]
 */
@Serializable
data class FileDeleteCommand(
    /**
     * @ref [io.komune.fs.s2.file.domain.model.FilePath.objectType]
     */
    val objectType: String?,

    /**
     * @ref [io.komune.fs.s2.file.domain.model.FilePath.objectId]
     */
    val objectId: String?,

    /**
     * @ref [io.komune.fs.s2.file.domain.model.FilePath.directory]
     */
    val directory: String?,

    /**
     * @ref [io.komune.fs.s2.file.domain.model.FilePath.name]
     */
    val name: String?
)
