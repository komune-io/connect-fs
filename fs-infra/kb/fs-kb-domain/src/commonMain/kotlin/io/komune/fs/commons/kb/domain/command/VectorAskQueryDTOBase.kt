package io.komune.fs.commons.kb.domain.command

import io.komune.fs.s2.file.domain.model.FileAskMessage
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@Serializable
data class VectorAskQueryDTOBase(
    override val question: String,
    override val history: List<FileAskMessage>,
    override val targetedFiles: List<String>
): VectorAskQueryDTO
