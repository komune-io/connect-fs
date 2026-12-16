package io.komune.fs.s2.file.domain.features.query

import io.komune.fs.s2.file.domain.model.File
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * @d2 result
 * @parent [FileListFunction]
 */
@Serializable
@SerialName("FileListResult")
data class FileListResult(
    /**
     * List of descriptors of the files within the given path.
     */
    val items: List<File>
)
