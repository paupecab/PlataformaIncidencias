package com.plataforma.incidencias.ui.access

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.plataforma.incidencias.R
import com.plataforma.incidencias.ui.theme.PlataformaIncidenciasTheme
import androidx.compose.material3.TextButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import com.plataforma.incidencias.data.auth.AuthRepository
import com.plataforma.incidencias.data.auth.FakeAuthRepository
import com.plataforma.incidencias.data.auth.LoginResult
import kotlinx.coroutines.launch

/**
 * Demo access (D05): no credential fields, a single action that enters the demo.
 * Buttons are at least 48 dp high, not only their touch area (FR-020).
 */
@Composable
fun AccessScreen(
    onEnterDemo: () -> Unit,
    onCreateAccount: () -> Unit,
    identifier: String,
    onIdentifierChange: (String) -> Unit,
    password: String,
    onPasswordChange: (String) -> Unit,
    authRepository: AuthRepository,
    onLoginSuccess: () -> Unit,
    showAccountCreated: Boolean = false,
    ) {
    var loginSubmitted by rememberSaveable { mutableStateOf(false) }
    var isSigningIn by remember { mutableStateOf(false) }
    var loginError by rememberSaveable { mutableStateOf<Int?>(null) }
    val scope = rememberCoroutineScope()

    val identifierMissing = identifier.isBlank()
    val passwordMissing = password.isEmpty()
    Scaffold { innerPadding ->
        // The Box centers the content; the scroll keeps it reachable with large font sizes (FR-021).
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center,
        ) {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Image(
                    painter = painterResource(R.drawable.incidencias_ciudadanas_logo),
                    contentDescription = null,
                    modifier = Modifier
                        .size(96.dp)
                        .clip(CircleShape),
                )
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.headlineSmall,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.semantics { heading() },
                )
                if (showAccountCreated) {
                    Text(
                        text = stringResource(R.string.access_account_created),
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
                OutlinedTextField(
                    value = identifier,
                    onValueChange = onIdentifierChange,
                    label = { Text(stringResource(R.string.access_identifier_label)) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    isError = loginSubmitted && identifierMissing,
                    supportingText = {
                        if (loginSubmitted && identifierMissing) {
                            Text(stringResource(R.string.access_identifier_required_error))
                        }
                    },
                    enabled = !isSigningIn
                )
                OutlinedTextField(
                    value = password,
                    onValueChange = onPasswordChange,
                    label = { Text(stringResource(R.string.access_password_label)) },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    visualTransformation = PasswordVisualTransformation(),
                    singleLine = true,
                    isError = loginSubmitted && passwordMissing,
                    supportingText = {
                        if (loginSubmitted && passwordMissing) {
                            Text(stringResource(R.string.access_password_required_error))
                        }
                    },
                    enabled = !isSigningIn
                )
                loginError?.let { messageId ->
                    Text(
                        text = stringResource(messageId),
                        color = MaterialTheme.colorScheme.error,
                    )
                }

                Button(
                    onClick = {
                        loginSubmitted = true

                        if (!identifierMissing && !passwordMissing && !isSigningIn) {
                            isSigningIn = true
                            loginError = null

                            scope.launch {
                                try {
                                    when (authRepository.login(identifier.trim(), password)) {
                                        LoginResult.CITIZEN_SIGNED_IN -> onLoginSuccess()
                                        LoginResult.INVALID_CREDENTIALS ->
                                            loginError = R.string.access_invalid_credentials_error
                                        LoginResult.ROLE_NOT_ALLOWED ->
                                            loginError = R.string.access_role_not_allowed_error
                                        LoginResult.CONNECTION_ERROR ->
                                            loginError = R.string.access_connection_error
                                    }
                                } finally {
                                    isSigningIn = false
                                }
                            }
                        }
                    },
                    enabled = !isSigningIn,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    val label = if (isSigningIn) R.string.access_signing_in else R.string.access_sign_in
                    Text(stringResource(label))
                }
                TextButton(onClick = onCreateAccount) {
                    Text(text = stringResource(R.string.create_account_title))
                }

                Column(
                    modifier = Modifier.padding(top = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    TextButton(
                        onClick = onEnterDemo,
                        modifier = Modifier.heightIn(min = 48.dp),
                    ) {
                        Text(
                            text = stringResource(R.string.access_enter_demo),
                            style = MaterialTheme.typography.labelMedium,
                        )
                    }
                    Text(
                        text = stringResource(R.string.access_demo_notice),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                    )
                }
            }
        }
    }
}

@Preview(name = "Acceso", widthDp = 360, heightDp = 800)
@Composable
private fun AccessScreenPreview() {
    PlataformaIncidenciasTheme {
        AccessScreen(
            onEnterDemo = {},
            onCreateAccount = {},
            identifier = "",
            onIdentifierChange = {},
            password = "",
            onPasswordChange = {},
            authRepository = FakeAuthRepository,
            onLoginSuccess = {}
        )
    }
}