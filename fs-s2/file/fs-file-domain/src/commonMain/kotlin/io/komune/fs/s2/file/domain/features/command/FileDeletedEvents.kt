package io.komune.fs.s2.file.domain.features.command

import kotlinx.serialization.Serializable

/**
 * @d2 event
 * @parent [FileDeleteFunction]
 */
@Serializable
data class FileDeletedEvents(
    val items: List<FileDeletedEvent>
)
