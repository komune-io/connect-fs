package io.komune.fs.api.config

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "fs")
data class FsProperties (
    val s3: S3Properties,
    val init: BucketInitProperties?,
    val space: SpaceProperties?,
)

const val SPACE_CLAIM_NAME = "space"
