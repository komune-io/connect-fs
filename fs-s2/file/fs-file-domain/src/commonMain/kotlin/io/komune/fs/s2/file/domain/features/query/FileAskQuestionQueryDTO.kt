package io.komune.fs.s2.file.domain.features.query

import io.komune.fs.s2.file.domain.model.FileAskMessageDTO
import io.komune.fs.s2.file.domain.model.FileAskMetadataDTO
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * @d2 query
 * @parent [FileAskQuestionFunction]
 */
@JsExport
@JsName("FileAskQuestionQueryDTO")
interface FileAskQuestionQueryDTO {
    /**
     * Question to ask to files.
     * @example "Where does the project take place?"
     */
    val question: String
    @Suppress("MaxLineLength") // the example answer is one JSON string and cannot be wrapped
    /**
     * Previous questions and answers in the context of the chat.
     * @example [[{
     *  "content": "What is the goal of the project?",
     *  "type": "HUMAN"
     * }, {
     *  "content": "Banana4All is an innovative initiative that aims to revolutionize the banana industry by focusing on making it more efficient and reducing its ecological impact. The project combines cutting-edge technologies, sustainable practices, and community engagement to create a holistic approach towards a greener and more sustainable banana industry.",
     *  "type": "AI"
     * }]]
     */
    val history: List<FileAskMessageDTO>

    /**
     * Optional filter to restrain the knowledge search on specific files.
     */
    val metadata: FileAskMetadataDTO
}
