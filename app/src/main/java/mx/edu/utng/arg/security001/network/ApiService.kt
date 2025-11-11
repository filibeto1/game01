package mx.edu.utng.arg.security001.network  // ← Cambiado de security01 a security001

import mx.edu.utng.arg.security001.models.LoginRequest   // ← Cambiado
import mx.edu.utng.arg.security001.models.LoginResponse  // ← Cambiado
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

interface ApiService {
    @POST("auth/login")
    suspend fun login(@Body loginRequest: LoginRequest): Response<LoginResponse>

    @GET("auth/validate")
    suspend fun validateToken(@Header("Authorization") token: String): Response<LoginResponse>

    @POST("auth/logout")
    suspend fun logout(@Header("Authorization") token: String): Response<Unit>
}