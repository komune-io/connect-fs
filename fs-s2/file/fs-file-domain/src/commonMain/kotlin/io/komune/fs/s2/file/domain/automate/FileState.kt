package io.komune.fs.s2.file.domain.automate

import kotlinx.serialization.Serializable
import s2.dsl.automate.S2State

@Serializable
enum class FileState(override var position: Int): S2State {
    Exists(0),
    Deleted(1)
}
