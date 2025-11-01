package com.librepdfeditor.ui.screens.editor

import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Redo
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.librepdfeditor.ui.screens.editor.components.*
import com.librepdfeditor.ui.screens.editor.models.EditorTool
import java.net.URLDecoder
import java.nio.charset.StandardCharsets

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditorScreen(
    pdfUri: String,
    onNavigateBack: () -> Unit,
    viewModel: EditorViewModel = viewModel()
) {
    val context = LocalContext.current
    val decodedUri = URLDecoder.decode(pdfUri, StandardCharsets.UTF_8.toString())
    val uri = Uri.parse(decodedUri)

    var selectedTool by remember { mutableStateOf(EditorTool.SELECT) }
    var showToolbar by remember { mutableStateOf(true) }
    var showPageManager by remember { mutableStateOf(false) }
    var showSearchDialog by remember { mutableStateOf(false) }

    LaunchedEffect(uri) {
        viewModel.loadPdf(context, uri)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("PDF Editor") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.undo() }) {
                        Icon(Icons.AutoMirrored.Filled.Undo, contentDescription = "Undo")
                    }
                    IconButton(onClick = { viewModel.redo() }) {
                        Icon(Icons.AutoMirrored.Filled.Redo, contentDescription = "Redo")
                    }
                    IconButton(onClick = { showSearchDialog = true }) {
                        Icon(Icons.Default.Search, contentDescription = "Search")
                    }
                    IconButton(onClick = { showPageManager = true }) {
                        Icon(Icons.Default.ViewAgenda, contentDescription = "Pages")
                    }
                    IconButton(onClick = { viewModel.savePdf(context) }) {
                        Icon(Icons.Default.Save, contentDescription = "Save")
                    }
                    var showMenu by remember { mutableStateOf(false) }
                    IconButton(onClick = { showMenu = true }) {
                        Icon(Icons.Default.MoreVert, contentDescription = "More")
                    }
                    DropdownMenu(
                        expanded = showMenu,
                        onDismissRequest = { showMenu = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Export") },
                            leadingIcon = {
                                Icon(Icons.Default.IosShare, contentDescription = null)
                            },
                            onClick = {
                                showMenu = false
                                viewModel.exportPdf(context)
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Merge PDFs") },
                            leadingIcon = {
                                Icon(Icons.Default.MergeType, contentDescription = null)
                            },
                            onClick = {
                                showMenu = false
                                // Show merge dialog
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Split PDF") },
                            leadingIcon = {
                                Icon(Icons.Default.CallSplit, contentDescription = null)
                            },
                            onClick = {
                                showMenu = false
                                // Show split dialog
                            }
                        )
                    }
                }
            )
        },
        bottomBar = {
            if (showToolbar) {
                EditorToolbar(
                    selectedTool = selectedTool,
                    onToolSelected = { selectedTool = it },
                    onToggleToolbar = { showToolbar = !showToolbar }
                )
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // PDF Viewer
            PdfViewer(
                modifier = Modifier.fillMaxSize(),
                viewModel = viewModel,
                selectedTool = selectedTool
            )

            // Page indicator
            viewModel.currentPage.value?.let { currentPage ->
                viewModel.totalPages.value?.let { totalPages ->
                    Surface(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(16.dp),
                        shape = MaterialTheme.shapes.small,
                        tonalElevation = 4.dp
                    ) {
                        Text(
                            text = "Page ${currentPage + 1} of $totalPages",
                            modifier = Modifier.padding(8.dp, 4.dp),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }

            // Floating toolbar toggle
            if (!showToolbar) {
                FloatingActionButton(
                    onClick = { showToolbar = true },
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(16.dp)
                ) {
                    Icon(Icons.Default.Edit, contentDescription = "Show toolbar")
                }
            }
        }

        // Dialogs
        if (showPageManager) {
            PageManagerDialog(
                viewModel = viewModel,
                onDismiss = { showPageManager = false }
            )
        }

        if (showSearchDialog) {
            SearchDialog(
                viewModel = viewModel,
                onDismiss = { showSearchDialog = false }
            )
        }
    }
}
