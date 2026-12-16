package io.komune.fs.s2.file.domain.features.query

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * @d2 result
 * @parent [FileDownloadFunction]
 */
@Serializable
@SerialName("FileDownloadResult")
data class FileDownloadResult(
    /**
     * Content as bytes[] of the file at the given path, or null if it doesn't exist.
     * @example []
     */
    val content: ByteArray?
)
