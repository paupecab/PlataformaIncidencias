package com.plataforma.incidencias.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.plataforma.incidencias.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip

/**
 * Common top bar. The back arrow is only shown when [onBack] is provided, with a 48 dp button
 * (FR-020; the Material 3 default is 40 dp visible).
 */
enum class AppTopBarStyle {
    Standard,
    Branded,
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(title: String, onBack: (() -> Unit)? = null, style: AppTopBarStyle = AppTopBarStyle.Standard,) {
    val scheme = MaterialTheme.colorScheme
    val isBranded = style == AppTopBarStyle.Branded
    TopAppBar(
        title = { Text(text = title, modifier = Modifier.semantics { heading() }) },
        navigationIcon = {
            if (onBack != null) {
                IconButton(onClick = onBack, modifier = Modifier.size(48.dp)) {
                    Icon(
                        painter = painterResource(R.drawable.ic_arrow_back),
                        contentDescription = stringResource(R.string.navigate_back),
                    )
                }
            } else if (isBranded) {
                Image(
                    painter = painterResource(R.drawable.incidencias_ciudadanas_logo),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(start = 12.dp, end = 4.dp)
                        .size(28.dp)
                        .clip(CircleShape),
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = if (isBranded) scheme.primary else scheme.surface,
            titleContentColor = if (isBranded) scheme.onPrimary else scheme.onSurface,
            navigationIconContentColor = if (isBranded) scheme.onPrimary else scheme.primary,
        ),
    )
}
