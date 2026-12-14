package com.plataforma.incidencias.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.plataforma.incidencias.data.Incident
import com.plataforma.incidencias.data.SampleIncidents
import com.plataforma.incidencias.data.auth.FakeAuthRepository
import com.plataforma.incidencias.data.findById
import com.plataforma.incidencias.ui.access.AccessScreen
import com.plataforma.incidencias.ui.access.CreateAccountScreen
import com.plataforma.incidencias.ui.home.HomeScreen
import com.plataforma.incidencias.ui.incidents.IncidentDetailScreen
import com.plataforma.incidencias.ui.incidents.MyIncidentsScreen
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember

/**
 * Navigation container: Access → Home → My incidents → Detail.
 *
 * [incidents] defaults to the demo catalog; tests pass a longer list to check scrolling.
 */
@Composable
fun AppNavigation(
    modifier: Modifier = Modifier,
    incidents: List<Incident> = SampleIncidents.all,
) {
    // Saved state: restored after rotation and after the system kills the process (FR-016).
    val backStack = rememberNavBackStack(Access)
    var accessIdentifier by rememberSaveable { mutableStateOf("") }
    var accessPassword by remember { mutableStateOf("") }
    var showAccountCreated by rememberSaveable { mutableStateOf(false) }

    NavDisplay(
        backStack = backStack,
        modifier = modifier,
        // Only called while there is a previous entry; at the root the system handles Back (D01).
        onBack = { backStack.navigateBack() },
        // Declared explicitly: keeps each entry's saveable state (such as the list scroll position)
        // while it stays in the back stack.
        entryDecorators = listOf(rememberSaveableStateHolderNavEntryDecorator()),
        entryProvider = entryProvider {
            entry<Access> {
                AccessScreen(
                    onEnterDemo = { backStack.enterDemo() },
                    onCreateAccount = { backStack.openCreateAccount() },
                    identifier = accessIdentifier,
                    onIdentifierChange = { accessIdentifier = it },
                    showAccountCreated = showAccountCreated,
                    password = accessPassword,
                    onPasswordChange = { accessPassword = it },
                    authRepository = FakeAuthRepository,
                    onLoginSuccess = {
                        if (backStack.enterDemo()) {
                            accessPassword = ""
                        }
                    },
                )
            }
            entry<CreateAccount> {
                CreateAccountScreen(
                    authRepository = FakeAuthRepository,
                    onAccountCreated = { username ->
                        if (backStack.navigateUpFrom(CreateAccount)) {
                            accessIdentifier = username
                            accessPassword = ""
                            showAccountCreated = true
                        }
                    },
                )
            }
            entry<Home> {
                HomeScreen(onOpenMyIncidents = { backStack.openMyIncidents() })
            }
            entry<MyIncidents> {
                MyIncidentsScreen(
                    incidents = incidents,
                    onIncidentClick = { backStack.openIncidentDetail(it.id) },
                    onBack = { backStack.navigateUpFrom(MyIncidents) },
                )
            }
            entry<IncidentDetail> { key ->
                IncidentDetailScreen(
                    incident = incidents.findById(key.incidentId),
                    onBack = { backStack.navigateUpFrom(key) },
                )
            }
        },
    )
}
