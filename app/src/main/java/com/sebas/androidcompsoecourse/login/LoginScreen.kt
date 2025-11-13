package com.sebas.androidcompsoecourse.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.sebas.androidcompsoecourse.navigation.Routes.HOME

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    onNavigate: (String) -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text("Hola Soy un topbar")
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("INICIE SESION")
            OutlinedTextField(
                value = "",
                onValueChange = {

                },
                label = {
                    Text("Ingresa user")
                }
            )
            OutlinedTextField(
                value = "",
                onValueChange = {

                },
                label = {
                    Text("Ingresa password")
                }
            )

            Button(
                onClick = {
                    onNavigate(HOME)
                }
            ) {
                Text("Inicie sesion")
            }

        }
    }
}