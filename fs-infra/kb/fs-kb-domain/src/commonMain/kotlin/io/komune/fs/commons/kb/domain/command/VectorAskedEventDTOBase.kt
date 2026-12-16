package io.komune.fs.commons.kb.domain.command

import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@Serializable
data class VectorAskedEventDTOBase(
    override val item: String
): VectorAskedEventDTO
