package io.komune.fs.api.config

/**
 * Specify the name of the JWT Claim Fs uses to identify the bucket to attach to the authenticated user.
 * @default space
 */
data class JwtProperties(
    val claim: String? = SPACE_CLAIM_NAME,
)
