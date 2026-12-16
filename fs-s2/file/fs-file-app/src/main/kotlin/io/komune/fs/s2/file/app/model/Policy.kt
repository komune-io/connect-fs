package io.komune.fs.s2.file.app.model

import com.fasterxml.jackson.annotation.JsonProperty

data class Policy(
    @JsonProperty("Version")
    val version: String = "2012-10-17",
    @JsonProperty("Statement")
    val statements: MutableList<Statement> = mutableListOf()
)

fun Policy.getOrAddStatementWith(effect: S3Effect, action: S3Action): Statement =
    getStatementWith(effect = effect, action = action)
        ?: Statement.with(effect = effect, action = action).also(statements::add)

fun Policy.getStatementWith(effect: S3Effect, action: S3Action): Statement? = statements.firstOrNull { statement ->
    statement.effect == effect.id && statement.actions.contains(action.id)
}

fun Statement.addResource(bucket: String, path: String) {
    resources.add(Statement.resourcePath(bucket = bucket, path = path))
}

fun Statement.removeResource(bucket: String, path: String) {
    resources.remove(Statement.resourcePath(bucket = bucket, path = path))
}
