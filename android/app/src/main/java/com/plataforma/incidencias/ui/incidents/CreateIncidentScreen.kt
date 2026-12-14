package com.plataforma.incidencias.ui.incidents

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.plataforma.incidencias.R
import com.plataforma.incidencias.ui.components.AppTopBar
import com.plataforma.incidencias.ui.components.AppTopBarStyle
import com.plataforma.incidencias.ui.theme.PlataformaIncidenciasTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.runtime.remember
import com.plataforma.incidencias.data.IncidentCategory

@Composable
fun CreateIncidentScreen(onBack: () -> Unit) {
    var description by rememberSaveable { mutableStateOf("") }
    var selectedCategory by rememberSaveable { mutableStateOf<IncidentCategory?>(null) }
    var categoryMenuExpanded by remember { mutableStateOf(false) }
    Scaffold(
        topBar = {
            AppTopBar(
                title = stringResource(R.string.create_incident_title),
                onBack = onBack,
                style = AppTopBarStyle.Branded,
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
        ) {
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text(stringResource(R.string.incident_description)) },
                modifier = Modifier.fillMaxWidth(),
                minLines = 4,
            )
            Box(modifier = Modifier.padding(top = 16.dp)) {
                OutlinedButton(
                    onClick = { categoryMenuExpanded = true },
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = stringResource(
                            selectedCategory?.label ?: R.string.create_incident_select_category,
                        ),
                    )
                }

                DropdownMenu(
                    expanded = categoryMenuExpanded,
                    onDismissRequest = { categoryMenuExpanded = false },
                ) {
                    IncidentCategory.entries.forEach { category ->
                        DropdownMenuItem(
                            text = { Text(stringResource(category.label)) },
                            onClick = {
                                selectedCategory = category
                                categoryMenuExpanded = false
                            },
                        )
                    }
                }
            }
        }
    }
}

@Preview(name = "Nueva incidencia", widthDp = 360, heightDp = 800)
@Composable
private fun CreateIncidentScreenPreview() {
    PlataformaIncidenciasTheme {
        CreateIncidentScreen(onBack = {})
    }
}

