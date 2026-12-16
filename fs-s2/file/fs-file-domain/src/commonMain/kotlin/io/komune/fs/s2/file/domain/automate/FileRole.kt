package io.komune.fs.s2.file.domain.automate

import kotlinx.serialization.Serializable
import s2.dsl.automate.S2Role

@Serializable
open class FileRole(open val name: String): S2Role {
    object Tracer: FileRole("Tracer")
    override fun toString(): String = name
}
