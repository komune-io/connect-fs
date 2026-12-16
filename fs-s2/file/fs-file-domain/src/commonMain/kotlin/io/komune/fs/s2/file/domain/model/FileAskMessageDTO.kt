package io.komune.fs.s2.file.domain.model

import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("ChatMessageDTO")
interface FileAskMessageDTO {
    val content: String
    val type: String
}
