package com.lynx.billing.exceptions

class ResourceNotFoundException(
    val resourceName: String,
    val id: Any,
    override val cause: Throwable? = null
): RuntimeException("$resourceName not found with id $id", cause )

