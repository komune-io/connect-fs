package io.komune.fs.s2.file.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Describe a path to a file within S3.
 * @d2 model
 * @parent [io.komune.fs.s2.file.domain.D2DirectoryPage]
 * @order 20
 */
@Serializable
@SerialName("DirectoryPath")
data class DirectoryPath(
    override val objectType: String,
    override val objectId: String,
    override val directory: String,
): DirectoryPathDTO {
    override fun toString() = "$objectType/$objectId/$directory"
        .substringBefore("//")
        .removeSuffix("/")

    fun toPartialPrefix(trailingSlash: Boolean = true) = toString().plus(if (trailingSlash) "/" else "")

    companion object {
        fun from(path: String): DirectoryPath {
            val parts = path.split("/", limit = 4).padEnd(size = 4)
            return DirectoryPath(
                objectType = parts[0],
                objectId = parts[1],
                directory = parts[2]
            )
        }

        private fun List<String>.padEnd(size: Int) = if (this.size < size) {
            this + List(size - this.size) { "" }
        } else {
            this
        }
    }
}

fun DirectoryPath.buildUrl(baseUrl: String, bucket: String, dnsStyle: Boolean): String = if (dnsStyle) {
    val (scheme, host) = baseUrl.removeSuffix("/").split("://")
    "$scheme://$bucket.$host/$this"
} else {
    "${baseUrl.removeSuffix("/")}/$bucket/$this"
}
