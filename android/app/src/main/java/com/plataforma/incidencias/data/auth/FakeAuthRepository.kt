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
}

interface AuthRepository {
    suspend fun register(request: RegistrationRequest): RegistrationResult
}

object FakeAuthRepository : AuthRepository {
    override suspend fun register(request: RegistrationRequest): RegistrationResult {
        delay(1_000)

        return when {
            request.username == "usuario.existente" -> RegistrationResult.DUPLICATE_USERNAME
            request.email == "correo.existente@example.com" -> RegistrationResult.DUPLICATE_EMAIL
            request.username == "conflicto.general" -> RegistrationResult.CONFLICT_WITHOUT_FIELD
            else -> RegistrationResult.CREATED
        }
    }
}