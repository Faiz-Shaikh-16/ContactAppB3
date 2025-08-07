package com.example.contactappb3.ui.screens

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import coil3.compose.AsyncImage
import com.example.contactappb3.viewModel.MyViewModel

@Composable
fun AddContact(
    viewModel: MyViewModel = hiltViewModel(), navController: NavHostController,
    name: String? = null,
    phoneNumber: String? = null,
    email: String? = null,
    id: Int? = null
) {

    val name = remember { mutableStateOf(name ?: "") }
    val phoneNumber = remember { mutableStateOf(phoneNumber ?: "") }
    val email = remember { mutableStateOf(email ?: "") }
    val image = remember { mutableStateOf<ByteArray?>(null) }
    val id = remember { mutableStateOf(id) }
    val imageUri = remember { mutableStateOf<Uri?>(null) }
    val context = LocalContext.current

    val pickImageLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    )
    { uri ->
        if (uri != null) {
            imageUri.value = uri

            val inputStream = context.contentResolver.openInputStream(uri)
            val byteArray = inputStream?.readBytes()
            image.value = byteArray
        }
    }


    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Button(
            onClick = {
                pickImageLauncher.launch(
                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                )
            }
        ) {
            Text(text = "Select Image")
        }

        if (imageUri.value == null) {
            Image(
                imageVector = Icons.Default.Person,
                contentDescription = null,
                modifier = Modifier.size(100.dp)
            )
        } else {
            AsyncImage(
                model = imageUri.value,
                contentDescription = null,
                modifier = Modifier.size(100.dp)
            )
        }

        TextField(
            value = name.value,
            onValueChange = { name.value = it },
            label = { Text("Name") }
        )

        TextField(
            value = phoneNumber.value,
            onValueChange = { phoneNumber.value = it },
            label = { Text("Phone Number") }
        )

        TextField(
            value = email.value,
            onValueChange = { email.value = it },
            label = { Text("Email") }
        )

        ElevatedButton(
            onClick = {
                if(name.value.isEmpty() || phoneNumber.value.isEmpty() || email.value.isEmpty()){
                    Toast.makeText(context, "Name and Phone are required!", Toast.LENGTH_SHORT).show()
                }
                else {
                    viewModel.addContact(
                        name = name.value,
                        phoneNumber = phoneNumber.value,
                        email = email.value,
                        image = image.value,
                        id = id.value
                    )
                    navController.popBackStack()
                }
            }
        ) {
            Text(text = if (id.value==null) "Add Contact" else "Update Contact")
        }
    }
}