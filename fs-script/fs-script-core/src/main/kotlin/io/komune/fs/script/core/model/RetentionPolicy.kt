package io.komune.fs.script.core.model

import kotlinx.serialization.Serializable

@Serializable
data class RetentionPolicy(
    val days: Int? = null,
    val versions: Int? = null
)
