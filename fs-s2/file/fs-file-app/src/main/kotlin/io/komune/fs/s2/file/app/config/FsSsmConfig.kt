package io.komune.fs.s2.file.app.config

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "fs.ssm")
data class FsSsmConfig(
    val channel: String,
    val chaincode: String,
    val signerName: String,
    val signerFile: String,
    val directories: List<String>?
)
