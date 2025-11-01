package com.librepdfeditor.ui.screens.editor.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.librepdfeditor.ui.screens.editor.models.EditorTool

@Composable
fun EditorToolbar(
    selectedTool: EditorTool,
    onToolSelected: (EditorTool) -> Unit,
    onToggleToolbar: () -> Unit
) {
    Surface(
        tonalElevation = 3.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ToolButton(
                icon = Icons.Default.TouchApp,
                label = "Select",
                isSelected = selectedTool == EditorTool.SELECT,
                onClick = { onToolSelected(EditorTool.SELECT) }
            )

            ToolButton(
                icon = Icons.Default.Highlight,
                label = "Highlight",
                isSelected = selectedTool == EditorTool.HIGHLIGHT,
                onClick = { onToolSelected(EditorTool.HIGHLIGHT) }
            )

            ToolButton(
                icon = Icons.Default.FormatUnderlined,
                label = "Underline",
                isSelected = selectedTool == EditorTool.UNDERLINE,
                onClick = { onToolSelected(EditorTool.UNDERLINE) }
            )

            ToolButton(
                icon = Icons.Default.FormatStrikethrough,
                label = "Strike",
                isSelected = selectedTool == EditorTool.STRIKETHROUGH,
                onClick = { onToolSelected(EditorTool.STRIKETHROUGH) }
            )

            ToolButton(
                icon = Icons.Default.Draw,
                label = "Draw",
                isSelected = selectedTool == EditorTool.DRAW,
                onClick = { onToolSelected(EditorTool.DRAW) }
            )

            ToolButton(
                icon = Icons.Default.TextFields,
                label = "Text",
                isSelected = selectedTool == EditorTool.TEXT,
                onClick = { onToolSelected(EditorTool.TEXT) }
            )

            ToolButton(
                icon = Icons.Default.Image,
                label = "Image",
                isSelected = selectedTool == EditorTool.IMAGE,
                onClick = { onToolSelected(EditorTool.IMAGE) }
            )

            ToolButton(
                icon = Icons.Default.Edit,
                label = "Sign",
                isSelected = selectedTool == EditorTool.SIGNATURE,
                onClick = { onToolSelected(EditorTool.SIGNATURE) }
            )

            ToolButton(
                icon = Icons.Default.Delete,
                label = "Eraser",
                isSelected = selectedTool == EditorTool.ERASER,
                onClick = { onToolSelected(EditorTool.ERASER) }
            )
        }
    }
}

@Composable
fun ToolButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    FilterChip(
        selected = isSelected,
        onClick = onClick,
        label = { Text(label) },
        leadingIcon = {
            Icon(
                imageVector = icon,
                contentDescription = label,
                modifier = Modifier.size(18.dp)
            )
        }
    )
}
