package io.komune.fs.commons.kb.domain.command

import io.komune.fs.s2.file.domain.model.FilePathDTO
import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@Serializable
data class VectorCreateCommandDTOBase(
    override val path: FilePathDTO,
    override val file: ByteArray,
    override val metadata: Map<String, String>
): VectorCreateCommandDTO
