package com.example.pw4.composables

import android.util.Patterns
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.example.pw4.forms.SignInForm
import com.example.pw4.forms.SignUpForm

@Composable
fun SubstationAuthLevel3() {
    var isRegisterMode by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Column(
            modifier = Modifier.widthIn(max = 480.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (isRegisterMode) {
                SignUpForm(
                    isLoading = isLoading,
                    onSignUp = { name, email, password, confirm ->
                        scope.launch {
                            isLoading = true
                            delay(500)
                            isLoading = false
                        }
                        validateRegistration(name, email, password, confirm)
                    },
                    onSwitchToSignIn = { isRegisterMode = false }
                )
            } else {
                SignInForm(
                    isLoading = isLoading,
                    onSignIn = { login, password ->
                        scope.launch {
                            isLoading = true
                            delay(500)
                            isLoading = false
                        }
                        validateLogin(login, password)
                    },
                    onSwitchToSignUp = { isRegisterMode = true }
                )
            }

            if (isLoading) {
                Spacer(modifier = Modifier.height(16.dp))
                CircularProgressIndicator()
            }
        }
    }
}

private fun validateLogin(login: String, password: String): String {
    return when {
        login.isBlank() || password.isBlank() -> "Заповніть усі поля"
        password.length < 6 -> "Пароль має містити щонайменше 6 символів"
        else -> "Авторизація успішна!"
    }
}

private fun validateRegistration(
    name: String,
    email: String,
    password: String,
    confirm: String
): String {
    return when {
        name.isBlank() || email.isBlank() || password.isBlank() || confirm.isBlank() -> "Заповніть усі поля"
        !Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches() -> "Некоректний формат Email"
        password.length < 6 -> "Пароль має містити щонайменше 6 символів"
        password != confirm -> "Паролі не співпадають"
        else -> "Реєстрація успішна!"
    }
}