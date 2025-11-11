package mx.edu.utng.arg.security001.models

data class LoginResponse(
    val success: Boolean,
    val message: String,
    val user: User? = null
)