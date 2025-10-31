@file:OptIn(ExperimentalMaterial3Api::class)

package com.sebas.androidcompsoecourse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ExitToApp
import androidx.compose.material.icons.automirrored.outlined.List
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.movableContentOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.sebas.androidcompsoecourse.ui.theme.AndroidCompsoeCourseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidCompsoeCourseTheme {
                LayoutMain()
            }
        }
    }
}


@Preview
@Composable
fun LayoutMain() {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text("Hola Soy un topbar")
                }
            )
        },
        bottomBar = {
            BottomAppBar {
                Text("Hola Soy un topbar")
                Text("Hola Soy un topbar")
            }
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
                onClick = {}
            ) {
                Text("Inicie sesion")
            }

            Row {
                Icon(
                    imageVector = Icons.AutoMirrored.Outlined.ExitToApp,
                    contentDescription = ""
                )

                Icon(
                    imageVector = Icons.AutoMirrored.Outlined.List,
                    contentDescription = ""
                )
            }
        }
    }
}
