package br.me.vitorcsouza.imobiliaria.core.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

data class UserProfile(
    val name: String,
    val email: String,
    val phone: String
)

class ProfileViewModel : ViewModel() {
    val userProfile = mutableStateOf(
        UserProfile(
            name = "Vitor Souza",
            email = "vitor@email.com",
            phone = "(11) 99999-9999"
        )
    )
}