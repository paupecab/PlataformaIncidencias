package com.plataforma.incidencias.ui.incidents

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.plataforma.incidencias.R
import com.plataforma.incidencias.data.Incident
import com.plataforma.incidencias.ui.components.AppTopBar
import com.plataforma.incidencias.ui.components.DemoDataNotice
import androidx.compose.ui.tooling.preview.Preview
import com.plataforma.incidencias.data.SampleIncidents
import com.plataforma.incidencias.ui.theme.PlataformaIncidenciasTheme
import com.plataforma.incidencias.ui.components.AppTopBarStyle

@Composable
fun MyIncidentsScreen(
    incidents: List<Incident>,
    onIncidentClick: (Incident) -> Unit,
    onBack: () -> Unit,
) {
    Scaffold(
        topBar = { AppTopBar(title = stringResource(R.string.my_incidents_title), onBack = onBack, style = AppTopBarStyle.Branded) },
    ) { innerPadding ->
        // rememberLazyListState is saveable: the entry decorator keeps the scroll position while the
        // detail is open, on rotation and after process death (FR-016).
        LazyColumn(
            state = rememberLazyListState(),
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item { DemoDataNotice() }
            items(incidents, key = { it.id }) { incident ->
                IncidentListItem(incident = incident, onClick = { onIncidentClick(incident) })
            }
        }
    }
}

/** The whole card is clickable (FR-008); long titles are cut to two lines here (FR-009 shows them in full). */
@Composable
private fun IncidentListItem(incident: Incident, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(
                text = incident.title,
                style = MaterialTheme.typography.titleMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = stringResource(incident.category.label) + " · " +
                    stringResource(incident.status.label),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Preview(name = "Mis incidencias", widthDp = 360, heightDp = 800)
@Composable
private fun MyIncidentsScreenPreview() {
    PlataformaIncidenciasTheme {
        MyIncidentsScreen(
            incidents = SampleIncidents.all,
            onIncidentClick = {},
            onBack = {},
        )
    }
}
