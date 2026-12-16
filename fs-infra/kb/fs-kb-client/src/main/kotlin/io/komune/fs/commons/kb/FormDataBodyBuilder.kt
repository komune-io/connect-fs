package io.komune.fs.commons.kb

import f2.client.ktor.common.F2DefaultJson
import io.ktor.client.request.forms.FormPart
import io.ktor.client.request.forms.formData
import io.ktor.http.ContentType
import io.ktor.http.Headers
import io.ktor.http.HttpHeaders

//TODO PUT THAT in F2
class FormDataBodyBuilder {
    private val formParts = mutableListOf<FormPart<*>>()

    fun toFormData() = formData { formParts.forEach { append(it) } }

    fun param(key: String, value: String, contentType: String? = null) {
        val headers = contentType
            ?.let { Headers.build { append(name = HttpHeaders.ContentType, value = it) } }
            ?: Headers.Empty

        formParts.add(FormPart(key = key, value = value, headers = headers))
    }

    inline fun <reified T> param(key: String, value: T) {
        val json = F2DefaultJson.encodeToString(value)
        param(key = key, value = json, contentType = ContentType.Application.Json.toString())
    }

    fun file(key: String, file: ByteArray, filename: String) {
        formParts.add(
            FormPart(
                key = key,
                value = file,
                headers = Headers.build { append(name = HttpHeaders.ContentDisposition, value = "filename=$filename") }
            )
        )
    }
}
