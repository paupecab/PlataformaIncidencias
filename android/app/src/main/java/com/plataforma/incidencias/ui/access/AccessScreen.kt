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

/**
 * Demo access (D05): no credential fields, a single action that enters the demo.
 * Buttons are at least 48 dp high, not only their touch area (FR-020).
 */
@Composable
fun AccessScreen(
    onEnterDemo: () -> Unit,
    onCreateAccount: () -> Unit,
    ) {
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
                Text(
                    text = stringResource(R.string.access_demo_notice),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
                Button(
                    onClick = onEnterDemo,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp)
                        .heightIn(min = 48.dp),
                ) {
                    Text(text = stringResource(R.string.access_enter_demo))
                }
                TextButton(onClick = onCreateAccount) {
                    Text(text = stringResource(R.string.create_account_title))
                }
            }
        }
    }
}

@Preview(name = "Acceso", widthDp = 360, heightDp = 800)
@Composable
private fun AccessScreenPreview() {
    PlataformaIncidenciasTheme {
        AccessScreen(onEnterDemo = {}, onCreateAccount = {})
    }
}