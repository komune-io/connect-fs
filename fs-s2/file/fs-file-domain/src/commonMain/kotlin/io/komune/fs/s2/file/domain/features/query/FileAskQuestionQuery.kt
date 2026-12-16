package io.komune.fs.s2.file.domain.features.query

import f2.dsl.fnc.F2Function
import io.komune.fs.s2.file.domain.model.FileAskMessage
import io.komune.fs.s2.file.domain.model.FileAskMetadata
import kotlinx.serialization.Serializable

/**
 * Ask a question to files.
 * @d2 function
 * @parent [io.komune.fs.s2.file.domain.D2FilePage]
 * @order 10
 */
typealias FileAskQuestionFunction = F2Function<FileAskQuestionQuery, FileAskQuestionResult>

/**
 * @d2 inherit
 */
@Serializable
data class FileAskQuestionQuery(
    override val question: String,
    override val history: List<FileAskMessage>,
    override val metadata: FileAskMetadata,
): FileAskQuestionQueryDTO
