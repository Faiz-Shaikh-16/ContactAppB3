package com.example.contactappb3.ui.screens.nav

import kotlinx.serialization.Serializable

sealed class Routes {

    @Serializable
    object HomeScreen

//    @Serializable
//    object AddContact

    @Serializable
    data class AddContact(
        val name: String? = null,
        val phoneNumber: String? = null,
        val email: String? = null,
        val id : Int? = null

    )
}