package io.komune.fs.script.core.model

import com.fasterxml.jackson.annotation.JsonProperty
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AccessPolicy(
    @SerialName("public")
    @JsonProperty("public")
    val isPublic: Boolean = false,
    val allowedOrigins: List<String>? = null
)
