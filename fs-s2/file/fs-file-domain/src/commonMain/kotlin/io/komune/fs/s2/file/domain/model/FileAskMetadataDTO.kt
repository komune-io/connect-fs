package io.komune.fs.s2.file.domain.model

import kotlin.js.JsExport
import kotlin.js.JsName

@JsExport
@JsName("ChatMetadataDTO")
interface FileAskMetadataDTO {
    val targetedFiles: List<String>
}
