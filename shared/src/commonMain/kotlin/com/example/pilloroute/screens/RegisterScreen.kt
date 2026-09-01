package com.example.pilloroute.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pilloroute.viewmodel.RegisterViewModel

@Composable
fun RegisterScreen(
    onBack: () -> Unit
) {

    val viewModel =
        remember {
            RegisterViewModel()
        }

    val state =
        viewModel.uiState

    LaunchedEffect(state.success) {
        if (state.success) {
            onBack()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Color(0xFFF2F5F8)
            )
            .verticalScroll(
                rememberScrollState()
            )
            .padding(24.dp)
    ) {

        Text(
            text = "Registro de chofer",
            color = Color(0xFF183A5A),
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(
            modifier =
                Modifier.height(20.dp)
        )

        Card(
            modifier =
                Modifier.fillMaxWidth(),
            shape =
                RoundedCornerShape(20.dp),
            colors =
                CardDefaults.cardColors(
                    containerColor =
                        Color.White
                )
        ) {

            Column(
                modifier =
                    Modifier.padding(20.dp)
            ) {

                OutlinedTextField(
                    value = state.nombre,
                    onValueChange =
                        viewModel::onNombreChange,
                    modifier =
                        Modifier.fillMaxWidth(),
                    label = {
                        Text("Nombre")
                    }
                )

                Spacer(
                    modifier =
                        Modifier.height(12.dp)
                )

                OutlinedTextField(
                    value = state.correo,
                    onValueChange =
                        viewModel::onCorreoChange,
                    modifier =
                        Modifier.fillMaxWidth(),
                    label = {
                        Text("Correo")
                    },
                    keyboardOptions =
                        KeyboardOptions(
                            keyboardType =
                                KeyboardType.Email
                        )
                )

                Spacer(
                    modifier =
                        Modifier.height(12.dp)
                )

                OutlinedTextField(
                    value = state.telefono,
                    onValueChange =
                        viewModel::onTelefonoChange,
                    modifier =
                        Modifier.fillMaxWidth(),
                    label = {
                        Text("Teléfono")
                    },
                    keyboardOptions =
                        KeyboardOptions(
                            keyboardType =
                                KeyboardType.Phone
                        )
                )

                Spacer(
                    modifier =
                        Modifier.height(12.dp)
                )

                OutlinedTextField(
                    value =
                        state.contrasena,
                    onValueChange =
                        viewModel::onContrasenaChange,
                    modifier =
                        Modifier.fillMaxWidth(),
                    label = {
                        Text("Contraseña")
                    },
                    visualTransformation =
                        PasswordVisualTransformation()
                )

                Spacer(
                    modifier =
                        Modifier.height(12.dp)
                )

                OutlinedTextField(
                    value =
                        state.confirmarContrasena,
                    onValueChange =
                        viewModel::onConfirmarChange,
                    modifier =
                        Modifier.fillMaxWidth(),
                    label = {
                        Text(
                            "Confirmar contraseña"
                        )
                    },
                    visualTransformation =
                        PasswordVisualTransformation()
                )

                if (
                    state.message != null &&
                    state.message != ""
                ) {

                    Spacer(
                        modifier =
                            Modifier.height(12.dp)
                    )

                    Text(
                        text = state.message,
                        color =
                            Color(0xFFB3261E)
                    )
                }

                Spacer(
                    modifier =
                        Modifier.height(20.dp)
                )

                Button(
                    onClick = {
                        viewModel.register()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    colors =
                        ButtonDefaults
                            .buttonColors(
                                containerColor =
                                    Color(
                                        0xFF183A5A
                                    )
                            )
                ) {

                    Text(
                        text =
                            if (
                                state.isLoading
                            ) {
                                "REGISTRANDO..."
                            } else {
                                "CREAR CUENTA"
                            },
                        color =
                            Color.White,
                        fontWeight =
                            FontWeight.Bold
                    )
                }

                Spacer(
                    modifier =
                        Modifier.height(12.dp)
                )

                Button(
                    onClick = onBack,
                    modifier =
                        Modifier.fillMaxWidth(),
                    colors =
                        ButtonDefaults
                            .buttonColors(
                                containerColor =
                                    Color(
                                        0xFFF7A82F
                                    )
                            )
                ) {

                    Text(
                        text =
                            "VOLVER AL LOGIN",
                        color =
                            Color(0xFF183A5A),
                        fontWeight =
                            FontWeight.Bold
                    )
                }
            }
        }
    }
}