package io.komune.fs.s2.file.domain.features.command

import f2.dsl.fnc.F2Function
import io.komune.fs.s2.file.domain.model.FilePath
import kotlinx.serialization.Serializable

/**
 * Upload a file to a given path. If a file already exists at this path, overwrite it.
 * @d2 function
 * @parent [io.komune.fs.s2.file.domain.D2FilePage]
 * @order 10
 */
typealias FileUploadFunction = F2Function<FileUploadCommand, FileUploadedEvent>

/**
 * @d2 command
 * @parent [FileUploadFunction]
 */
@Serializable
data class FileUploadCommand(
    /**
     * Path of the file to upload.
     */
    val path: FilePath,

    /**
     * Additional metadata of the file.
     */
    val metadata: Map<String, String> = emptyMap(),

    /**
     * If true, will vectorize and upload the content and given metadata of the file to a vector store.<br/>
     * /!\ The vector store API url needs to be configured for this to work.
     * @example false
     */
    val vectorize: Boolean? = false
)
