package com.plataforma.incidencias.ui.incidents

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.plataforma.incidencias.R
import com.plataforma.incidencias.data.Incident
import com.plataforma.incidencias.ui.components.AppTopBar
import com.plataforma.incidencias.ui.components.DemoDataNotice
import java.text.DateFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Locale
import androidx.compose.ui.tooling.preview.Preview
import com.plataforma.incidencias.data.SampleIncidents
import com.plataforma.incidencias.ui.components.AppTopBarStyle
import com.plataforma.incidencias.ui.theme.PlataformaIncidenciasTheme

/** Shows the incident that was tapped, or a message if its id is not in the catalog. */
@Composable
fun IncidentDetailScreen(incident: Incident?, onBack: () -> Unit) {
    Scaffold(
        topBar = { AppTopBar(title = stringResource(R.string.incident_detail_title), onBack = onBack, style = AppTopBarStyle.Branded) },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            DemoDataNotice()
            if (incident == null) {
                Text(
                    text = stringResource(R.string.incident_not_found),
                    style = MaterialTheme.typography.bodyLarge,
                )
            } else {
                Text(
                    text = incident.title,
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.semantics { heading() },
                )
                DetailField(stringResource(R.string.incident_category), stringResource(incident.category.label))
                DetailField(stringResource(R.string.incident_status), stringResource(incident.status.label))
                DetailField(stringResource(R.string.incident_location), incident.location)
                DetailField(
                    stringResource(R.string.incident_reported_on),
                    remember(incident.reportedOn) { formatReportedOn(incident.reportedOn) },
                )
                DetailField(stringResource(R.string.incident_description), incident.description)
            }
        }
    }
}

/** Label and value read together by screen readers. */
@Composable
private fun DetailField(label: String, value: String) {
    Column(modifier = Modifier.semantics(mergeDescendants = true) {}) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(text = value, style = MaterialTheme.typography.bodyLarge)
    }
}

private val Spanish: Locale = Locale.forLanguageTag("es-ES")

/**
 * Formats an ISO date (yyyy-MM-dd) as a long Spanish date, for example "20 de octubre de 2026".
 * Uses java.text because java.time needs API 26 and minSdk is 24.
 */
internal fun formatReportedOn(isoDate: String, locale: Locale = Spanish): String {
    val parser = SimpleDateFormat("yyyy-MM-dd", Locale.ROOT).apply { isLenient = false }
    val date = try {
        parser.parse(isoDate)
    } catch (_: ParseException) {
        null
    } ?: return isoDate
    return DateFormat.getDateInstance(DateFormat.LONG, locale).format(date)
}

@Preview(name = "Detalle de incidencia", widthDp = 360, heightDp = 800)
@Composable
private fun IncidentDetailScreenPreview() {
    PlataformaIncidenciasTheme {
        IncidentDetailScreen(
            incident = SampleIncidents.all.first(),
            onBack = {},
        )
    }
}