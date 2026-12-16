package io.komune.fs.commons.kb.domain.command

import f2.dsl.fnc.F2Function
import io.komune.fs.s2.file.domain.model.FileAskMessageDTO
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * Ask question  on a file.
 * @d2 function
 * @parent [io.komune.fs.commons.kb.domain.D2VectorF2Page]
 * @order 20
 */
typealias VectorAskFunction = F2Function<VectorAskQueryDTOBase, VectorAskedEventDTOBase>

/**
 * @d2 command
 * @parent [VectorAskFunction]
 */
@JsExport
@JsName("VectorAskQueryDTO")
interface VectorAskQueryDTO {
    val question: String
    val history: List<FileAskMessageDTO>
    val targetedFiles: List<String>
}
