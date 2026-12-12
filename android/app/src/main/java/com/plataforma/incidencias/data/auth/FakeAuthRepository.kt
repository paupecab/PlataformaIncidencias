package com.plataforma.incidencias.data.auth

import kotlinx.coroutines.delay

enum class RegistrationResult {
    CREATED,
    DUPLICATE_USERNAME,
}

interface AuthRepository {
    suspend fun register(username: String): RegistrationResult
}

object FakeAuthRepository : AuthRepository {
    override suspend fun register(username: String): RegistrationResult {
        delay(1_000)

        return if (username == "usuario.existente") {
            RegistrationResult.DUPLICATE_USERNAME
        } else {
            RegistrationResult.CREATED
        }
    }
}