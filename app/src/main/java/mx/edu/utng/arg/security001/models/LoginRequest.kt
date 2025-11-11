package mx.edu.utng.arg.security001.models

data class LoginRequest(
    val email: String,
    val password: String
)