package com.plataforma.incidencias.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.plataforma.incidencias.R
import com.plataforma.incidencias.ui.components.AppTopBar
import com.plataforma.incidencias.ui.components.DemoDataNotice
import com.plataforma.incidencias.ui.theme.PlataformaIncidenciasTheme
import com.plataforma.incidencias.ui.components.AppTopBarStyle

/** Root screen after entering the demo. No back arrow and no controls without a function (FR-006). */
@Composable
fun HomeScreen(
    onOpenMyIncidents: () -> Unit,
    onOpenCreateIncident: () -> Unit,
) {
    Scaffold(topBar = { AppTopBar(title = stringResource(R.string.home_title), style = AppTopBarStyle.Branded) }) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            DemoDataNotice()
            Text(
                text = stringResource(R.string.home_intro),
                style = MaterialTheme.typography.bodyLarge,
            )
            Button(
                onClick = onOpenCreateIncident,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp),
            ) {
                Text(text = stringResource(R.string.create_incident_title))
            }
            Button(
                onClick = onOpenMyIncidents,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp),
            ) {
                Text(text = stringResource(R.string.home_open_my_incidents))
            }
        }
    }
}

@Preview(name = "Inicio", widthDp = 360, heightDp = 800)
@Composable
private fun HomeScreenPreview() {
    PlataformaIncidenciasTheme {
        HomeScreen(
            onOpenMyIncidents = {},
            onOpenCreateIncident = {},
        )
    }
}
