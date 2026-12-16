package io.komune.fs.commons.kb.domain.command

import f2.dsl.cqrs.Event
import kotlin.js.JsExport
import kotlin.js.JsName

/**
 * @d2 event
 * @parent [VectorCreateFunction]
 */
@JsExport
@JsName("VectorCreatedEventDTO")
interface VectorCreatedEventDTO: Event
