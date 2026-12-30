package app.valenced.manager.ui.components

import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

@Composable
fun ThinDivider() = HorizontalDivider(
    color = MaterialTheme.colorScheme.onSurface.copy(0.1f),
    thickness = 0.5.dp,
)