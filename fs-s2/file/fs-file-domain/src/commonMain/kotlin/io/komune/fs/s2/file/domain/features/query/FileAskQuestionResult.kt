package io.komune.fs.s2.file.domain.features.query

import kotlinx.serialization.Serializable

/**
 * @d2 inherit
 */
@Serializable
data class FileAskQuestionResult(
    override val item: String
): FileAskQuestionResultDTO
