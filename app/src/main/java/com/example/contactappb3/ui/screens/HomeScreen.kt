package com.example.contactappb3.ui.screens

import android.graphics.drawable.shapes.OvalShape
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.room.Delete
import coil3.compose.AsyncImage
import coil3.compose.SubcomposeAsyncImage
import com.example.contactappb3.model.database.Contact
import com.example.contactappb3.ui.screens.nav.Routes
import com.example.contactappb3.viewModel.MyViewModel

@Composable
fun HomeScreen(viewModel: MyViewModel = hiltViewModel(), navController: NavHostController) {

    val contactState = viewModel.getContacts.collectAsState()

    LaunchedEffect(key1 = Unit) {
        viewModel.getAllContacts()
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate(Routes.AddContact(
                        name = "",
                        phoneNumber = "",
                        email = "",
                    ))
                },
                containerColor = Color.Yellow,
                modifier = Modifier.size(80.dp)
            ) {
                Icon(
                    Icons.Default.Add,
                    contentDescription = null,
                    modifier = Modifier.size(50.dp)
                )
            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            if (contactState.value.isEmpty()) {
                Text("No contacts found", Modifier.padding(16.dp))
            } else {
                LazyColumn {
                    items(contactState.value) {
                        eachCard(
                            contact = it,
                            onDelete = {
                                viewModel.deleteContact(it)
                            },
                            onClick = {
                                navController.navigate(Routes.AddContact(
                                    name = it.name,
                                    phoneNumber = it.phoneNumber,
                                    email = it.email,
                                    id = it.id
                                ))
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun eachCard(contact: Contact, onDelete:()-> Unit, onClick:()-> Unit) {
    Card(modifier = Modifier.padding(vertical = 5.dp).clickable{
        onClick()
    }, elevation = CardDefaults.cardElevation(10.dp),
        colors = CardDefaults.cardColors(
            Color.White,
            contentColor = Color.Black
        )) {

        Row(modifier = Modifier.fillMaxWidth().
        padding(8.dp),
            verticalAlignment = Alignment.CenterVertically) {
            SubcomposeAsyncImage(
                model = contact.image,
                contentDescription = null,
                modifier = Modifier.size(80.dp).clip(CircleShape)
                    .background(Color.LightGray),
                error = {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        modifier = Modifier.clip(CircleShape).
                        background(Color.LightGray)
                    )
                }
            )

            Spacer(modifier = Modifier.width(8.dp))
            Column(
                modifier = Modifier.weight(1f)

                    .padding(horizontal = 5.dp, vertical = 12.dp)
            ) {

                Text(contact.name)
                Text(contact.phoneNumber)
                Text(contact.email)


            }
            IconButton(onClick = onDelete) {
                Icon(
                    Icons.Default.Delete,
                    contentDescription = null,
                    modifier = Modifier.size(50.dp)
                )
            }
        }

    }
}