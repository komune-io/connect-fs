package io.komune.fs.api.config

import org.springframework.boot.context.properties.bind.Name

data class S3Properties(
    val internalUrl: String,
    val externalUrl: String,
    val region: String? = null,
    val username: String,
    val password: String,
    @Name("dns")
    val isDns: Boolean = false,
)
