package com.librepdfeditor.ui.screens.settings

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.librepdfeditor.BuildConfig

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onNavigateBack: () -> Unit
) {
    var showAboutDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Theme Settings
            SettingSection(title = "Appearance")

            SettingItem(
                icon = Icons.Default.Palette,
                title = "Theme",
                subtitle = "System default",
                onClick = { /* Show theme selector */ }
            )

            Divider(modifier = Modifier.padding(horizontal = 16.dp))

            // Editor Settings
            SettingSection(title = "Editor")

            SettingItem(
                icon = Icons.Default.ZoomIn,
                title = "Default Zoom",
                subtitle = "Fit to width",
                onClick = { /* Show zoom options */ }
            )

            SettingItem(
                icon = Icons.Default.Colorize,
                title = "Default Annotation Color",
                subtitle = "Yellow",
                onClick = { /* Show color picker */ }
            )

            Divider(modifier = Modifier.padding(horizontal = 16.dp))

            // About
            SettingSection(title = "About")

            SettingItem(
                icon = Icons.Default.Info,
                title = "About",
                subtitle = "Version ${BuildConfig.VERSION_NAME}",
                onClick = { showAboutDialog = true }
            )

            SettingItem(
                icon = Icons.Default.Code,
                title = "Open Source Licenses",
                subtitle = "View licenses",
                onClick = { /* Show licenses */ }
            )
        }

        if (showAboutDialog) {
            AboutDialog(onDismiss = { showAboutDialog = false })
        }
    }
}

@Composable
fun SettingSection(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(16.dp, 16.dp, 16.dp, 8.dp)
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun AboutDialog(onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Icon(
                imageVector = Icons.Default.Description,
                contentDescription = null,
                modifier = Modifier.size(48.dp)
            )
        },
        title = { Text("LibrePDF Editor") },
        text = {
            Column {
                Text("Version: ${BuildConfig.VERSION_NAME}")
                Spacer(modifier = Modifier.height(8.dp))
                Text("A free and open-source PDF editor for Android")
                Spacer(modifier = Modifier.height(8.dp))
                Text("License: GPL-3.0")
                Spacer(modifier = Modifier.height(8.dp))
                Text("Made for F-Droid")
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("OK")
            }
        }
    )
}
