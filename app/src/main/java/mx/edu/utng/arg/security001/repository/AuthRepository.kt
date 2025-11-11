package mx.edu.utng.arg.security001.repository

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import mx.edu.utng.arg.security001.models.User
import mx.edu.utng.arg.security001.security.SecureStorage

class AuthRepository(context: Context) {
    private val secureStorage = SecureStorage(context)

    // Simulación temporal sin API
    suspend fun login(email: String, password: String): Result<User> {
        return withContext(Dispatchers.IO) {
            try {
                // Validaciones básicas
                if (email.isBlank() || password.isBlank()) {
                    return@withContext Result.failure(
                        Exception("El email y la contraseña son obligatorios")
                    )
                }

                if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    return@withContext Result.failure(
                        Exception("El formato del email no es válido")
                    )
                }

                // Simular login exitoso para testing
                if (email == "test@test.com" && password == "123456") {
                    val mockUser = User(
                        id = "1",
                        email = email,
                        name = "Usuario de Prueba",
                        token = "mock_jwt_token_12345"
                    )
                    secureStorage.saveUserSession(mockUser)
                    Result.success(mockUser)
                } else {
                    Result.failure(Exception("Credenciales incorrectas"))
                }
            } catch (e: Exception) {
                Result.failure(Exception("Error de conexión: ${e.localizedMessage}"))
            }
        }
    }

    fun isLoggedIn(): Boolean {
        return secureStorage.isLoggedIn()
    }

    fun getCurrentUser(): User? {
        return secureStorage.getUserData()
    }

    suspend fun validateToken(): Result<Boolean> {
        return withContext(Dispatchers.IO) {
            try {
                // Simular validación exitosa
                Result.success(secureStorage.isLoggedIn())
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    suspend fun logout(): Result<Boolean> {
        return withContext(Dispatchers.IO) {
            try {
                secureStorage.clearSession()
                Result.success(true)
            } catch (e: Exception) {
                secureStorage.clearSession()
                Result.failure(e)
            }
        }
    }

    fun updateActivity() {
        secureStorage.updateSessionTimestamp()
    }
}