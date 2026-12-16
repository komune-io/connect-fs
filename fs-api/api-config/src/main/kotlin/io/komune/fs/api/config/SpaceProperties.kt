package io.komune.fs.api.config

/**
 * There are two ways to configure the bucket name.
 *   * Specify a hardcoded name
 *   * By a claim in a jwt
 */
data class SpaceProperties(
    val name: String?,
    val jwt: JwtProperties?

)
