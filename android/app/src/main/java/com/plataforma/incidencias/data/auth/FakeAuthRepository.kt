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
enum class LoginResult {
    CITIZEN_SIGNED_IN,
    INVALID_CREDENTIALS,
}

interface AuthRepository {
    suspend fun register(request: RegistrationRequest): RegistrationResult
    suspend fun login(identifier: String, password: String): LoginResult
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
    override suspend fun login(identifier: String, password: String): LoginResult {
        delay(1_000)

        val knownIdentifier =
            identifier == "usuario.nuevo" || identifier == "nuevo@example.com"

        return if (knownIdentifier && password == "Prueba123") {
            LoginResult.CITIZEN_SIGNED_IN
        } else {
            LoginResult.INVALID_CREDENTIALS
        }
    }
}