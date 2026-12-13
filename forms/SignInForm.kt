package com.example.pw4.forms

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun SignInForm(
    isLoading: Boolean,
    onSignIn: (String, String) -> String,
    onSwitchToSignUp: () -> Unit
) {
    var login by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Text("Вхід оператора підстанції", fontSize = 22.sp, modifier = Modifier.padding(bottom = 16.dp))

    OutlinedTextField(
        value = login,
        onValueChange = { login = it },
        label = { Text("Логін") },
        enabled = !isLoading,
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
    Spacer(modifier = Modifier.height(8.dp))

    OutlinedTextField(
        value = password,
        onValueChange = { password = it },
        label = { Text("Пароль") },
        enabled = !isLoading,
        singleLine = true,
        visualTransformation = PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        modifier = Modifier.fillMaxWidth()
    )
    Spacer(modifier = Modifier.height(16.dp))

    Button(
        onClick = { message = onSignIn(login, password) },
        enabled = !isLoading,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Увійти")
    }
    Spacer(modifier = Modifier.height(8.dp))

    TextButton(onClick = onSwitchToSignUp, enabled = !isLoading) {
        Text("Ще немає акаунту? Зареєструватися")
    }
    Spacer(modifier = Modifier.height(12.dp))

    Text(
        text = message,
        color = if (message.contains("успішна")) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
    )
}