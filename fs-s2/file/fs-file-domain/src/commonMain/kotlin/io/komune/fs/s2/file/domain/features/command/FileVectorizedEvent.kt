package io.komune.fs.s2.file.domain.features.command

import io.komune.fs.s2.file.domain.model.FilePath
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * @d2 event
 * @parent [FileVectorizeFunction]
 */
@Serializable
@SerialName("FileVectorizedEvent")
data class FileVectorizedEvent(
    /**
     * Path of the vectorized file.
     */
    val path: FilePath
)
