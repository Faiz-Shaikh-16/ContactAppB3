package com.example.contactappb3.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.contactappb3.model.database.Contact
import com.example.contactappb3.model.database.ContactDatabase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MyViewModel @Inject constructor(
    private val database: ContactDatabase
): ViewModel() {

    private val _getContacts = MutableStateFlow<List<Contact>>(emptyList())
    val getContacts = _getContacts.asStateFlow()

    fun getAllContacts(){
        viewModelScope.launch(Dispatchers.IO) {
            database.getDoa().getAllContacts().collect {   //collect the flow
                _getContacts.value = it
            }
        }
    }

    fun addContact(name: String, phoneNumber: String, email: String, image: ByteArray? = null, id: Int?){
        val contact = Contact(
            name = name,
            phoneNumber = phoneNumber,
            email = email,
            image = image,
            id = id
        )
        viewModelScope.launch(Dispatchers.IO) {
            database.getDoa().upsertContact(contact)
        }
    }

    fun deleteContact(contact: Contact){
        viewModelScope.launch(Dispatchers.IO) {
            database.getDoa().deleteContact(contact)
        }
    }
}