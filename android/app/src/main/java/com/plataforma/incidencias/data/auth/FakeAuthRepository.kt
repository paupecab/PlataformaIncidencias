package com.plataforma.incidencias.data.auth

import kotlinx.coroutines.delay

class RegistrationRequest(
    val username: String,
    val email: String,
    val password: String,
    val alias: String?,
)

enum class RegistrationResult {
    CREATED,
    DUPLICATE_USERNAME,
    DUPLICATE_EMAIL,
    CONFLICT_WITHOUT_FIELD,
    INVALID_USERNAME_FORMAT,
}

interface AuthRepository {
    suspend fun register(request: RegistrationRequest): RegistrationResult
}

object FakeAuthRepository : AuthRepository {
    private val usernamePattern = Regex("[A-Za-z0-9._-]+")
    override suspend fun register(request: RegistrationRequest): RegistrationResult {
        delay(1_000)

        return when {
            !usernamePattern.matches(request.username) -> RegistrationResult.INVALID_USERNAME_FORMAT
            request.username == "usuario.existente" -> RegistrationResult.DUPLICATE_USERNAME
            request.email == "correo.existente@example.com" -> RegistrationResult.DUPLICATE_EMAIL
            request.username == "conflicto.general" -> RegistrationResult.CONFLICT_WITHOUT_FIELD
            else -> RegistrationResult.CREATED
        }
    }
}