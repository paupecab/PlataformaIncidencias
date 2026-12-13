package com.plataforma.incidencias.ui.access

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.plataforma.incidencias.R
import com.plataforma.incidencias.ui.theme.PlataformaIncidenciasTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.remember
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import android.util.Patterns
import androidx.compose.material3.Button
import androidx.compose.runtime.rememberCoroutineScope
import com.plataforma.incidencias.data.auth.AuthRepository
import com.plataforma.incidencias.data.auth.FakeAuthRepository
import com.plataforma.incidencias.data.auth.RegistrationRequest
import com.plataforma.incidencias.data.auth.RegistrationResult
import kotlinx.coroutines.launch

@Composable
fun CreateAccountScreen(
    authRepository: AuthRepository,
    onAccountCreated: (String) -> Unit,
) {
    var username by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var alias by rememberSaveable { mutableStateOf("") }

    var usernameServerError by rememberSaveable { mutableStateOf<Int?>(null) }
    var duplicateEmail by rememberSaveable { mutableStateOf<String?>(null) }
    val emailTaken = duplicateEmail == email.trim()
    var registrationConflict by rememberSaveable { mutableStateOf(false) }

    var submitted by rememberSaveable { mutableStateOf(false) }
    var isSubmitting by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    val usernameMissing = username.isBlank()
    val usernameError = if (submitted && usernameMissing) {
        R.string.create_account_required_error
    } else {
        usernameServerError
    }

    val emailError = when {
        email.isBlank() -> R.string.create_account_required_error
        !Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches() ->
            R.string.create_account_email_format_error
        else -> null
    }

    val passwordError = when {
        password.isEmpty() -> R.string.create_account_required_error
        password.codePointCount(0, password.length) < 8 ->
            R.string.create_account_password_too_short_error
        else -> null
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
    ) {
        Text(
            text = stringResource(R.string.create_account_title),
            style = MaterialTheme.typography.headlineSmall,
        )

        OutlinedTextField(
            value = username,
            onValueChange = {
                username = it
                usernameServerError = null
            },

            label = { Text(stringResource(R.string.create_account_username_label)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            isError = usernameError != null,
            supportingText = {
                if (usernameError != null) {
                    Text(stringResource(usernameError))
                }
            },
        )
        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
                duplicateEmail = null
            },
            label = { Text(stringResource(R.string.create_account_email_label)) },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            singleLine = true,
            isError = submitted && emailError != null,
            supportingText = {
                if (submitted && emailError != null) {
                    Text(stringResource(emailError))
                }
            },
        )

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text(stringResource(R.string.create_account_password_label)) },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true,
            isError = submitted && (emailError != null || emailTaken),
            supportingText = {
                if (submitted && emailError != null) {
                    Text(stringResource(emailError))
                } else if (emailTaken) {
                    Text(stringResource(R.string.create_account_email_taken_error))
                }
            },
        )

        OutlinedTextField(
            value = alias,
            onValueChange = { alias = it },
            label = { Text(stringResource(R.string.create_account_alias_label)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
        )

        if (registrationConflict) {
            Text(
                text = stringResource(R.string.create_account_conflict_error),
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.fillMaxWidth(),
            )
        }

        Button(
            onClick = {
                submitted = true
                val formIsValid = !usernameMissing && emailError == null && passwordError == null

                if (formIsValid && !isSubmitting) {
                    isSubmitting = true
                    registrationConflict = false
                    val request = RegistrationRequest(
                        username = username.trim(),
                        email = email.trim(),
                        password = password,
                        alias = alias.takeIf { it.isNotBlank() },
                    )
                    scope.launch {
                        try {
                            val result = authRepository.register(request)
                            registrationConflict = result == RegistrationResult.CONFLICT_WITHOUT_FIELD

                            usernameServerError = if (request.username == username.trim()) {
                                when (result) {
                                    RegistrationResult.DUPLICATE_USERNAME ->
                                        R.string.create_account_username_taken_error
                                    RegistrationResult.INVALID_USERNAME_FORMAT ->
                                        R.string.create_account_username_format_error
                                    else -> null
                                }
                            } else {
                                null
                            }
                            duplicateEmail = request.email.takeIf {
                                result == RegistrationResult.DUPLICATE_EMAIL
                            }
                            if (result == RegistrationResult.CREATED) {
                                onAccountCreated(request.username)
                            }
                        } finally {
                            isSubmitting = false
                        }
                    }
                }
            },
            enabled = !isSubmitting,
            modifier = Modifier.fillMaxWidth(),
        ) {
            val label = if (isSubmitting) {
                R.string.create_account_submitting
            } else {
                R.string.create_account_title
            }
            Text(stringResource(label))
        }
    }
}

@Preview(name = "Crear cuenta", widthDp = 360, heightDp = 800)
@Composable
private fun CreateAccountScreenPreview() {
    PlataformaIncidenciasTheme {
        CreateAccountScreen(authRepository = FakeAuthRepository, onAccountCreated = {})
    }
}