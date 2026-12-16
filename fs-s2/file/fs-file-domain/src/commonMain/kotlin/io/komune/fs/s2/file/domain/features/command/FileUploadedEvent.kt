package io.komune.fs.s2.file.domain.features.command

import io.komune.fs.s2.file.domain.automate.FileId
import io.komune.fs.s2.file.domain.model.FilePath
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * @d2 event
 * @parent [FileUploadFunction]
 */
@Serializable
@SerialName("FileUploadedEvent")
data class FileUploadedEvent(
    /**
     * Identifier of the uploaded file.
     */
    val id: FileId,

    /**
     * Path of the uploaded file.
     */
    val path: FilePath,

    /**
     * External URL to access the uploaded file.
     * @example [io.komune.fs.s2.file.domain.model.File.url]
     */
    val url: String,

    /**
     * Hash of the uploaded file content.
     * @example "rPpebW/JVqIlEg/HLu4H3GXS2dB+34TZnZjz54wm2a4="
     */
    val hash: String,

    /**
     * Additional metadata of the uploaded file.
     * @example [io.komune.fs.s2.file.domain.model.File.metadata]
     */
    val metadata: Map<String, String>,

    /**
     * File upload date.
     * @example 1650356237000
     */
    val time: Long
)
