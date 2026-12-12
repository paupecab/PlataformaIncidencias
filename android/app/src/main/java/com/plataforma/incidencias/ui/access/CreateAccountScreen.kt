package com.plataforma.incidencias.ui.access

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.plataforma.incidencias.R
import com.plataforma.incidencias.ui.theme.PlataformaIncidenciasTheme

@Composable
fun CreateAccountScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = stringResource(R.string.create_account_title),
            style = MaterialTheme.typography.headlineSmall,
        )
    }
}

@Preview(name = "Crear cuenta")
@Composable
private fun CreateAccountScreenPreview() {
    PlataformaIncidenciasTheme {
        CreateAccountScreen()
    }
}