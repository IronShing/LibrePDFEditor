package com.librepdfeditor.ui.screens.editor.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import com.github.barteksc.pdfviewer.PDFView
import com.github.barteksc.pdfviewer.scroll.DefaultScrollHandle
import com.librepdfeditor.ui.screens.editor.EditorViewModel
import com.librepdfeditor.ui.screens.editor.models.EditorTool

@Composable
fun PdfViewer(
    modifier: Modifier = Modifier,
    viewModel: EditorViewModel,
    selectedTool: EditorTool
) {
    val context = LocalContext.current
    val isLoading by viewModel.isLoading
    val pdfFile by viewModel.pdfFile

    Box(modifier = modifier) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center)
            )
        } else if (pdfFile != null) {
            AndroidView(
                factory = { ctx ->
                    PDFView(ctx, null).apply {
                        pdfFile?.let { file ->
                            fromFile(file)
                                .enableSwipe(true)
                                .swipeHorizontal(false)
                                .enableDoubletap(true)
                                .defaultPage(0)
                                .enableAnnotationRendering(true)
                                .scrollHandle(DefaultScrollHandle(ctx))
                                .spacing(10)
                                .onPageChange { page, pageCount ->
                                    viewModel.currentPage.value = page
                                    viewModel.totalPages.value = pageCount
                                }
                                .onLoad { pageCount ->
                                    viewModel.totalPages.value = pageCount
                                }
                                .onError { throwable ->
                                    throwable.printStackTrace()
                                }
                                .load()
                        }
                    }
                },
                modifier = Modifier.fillMaxSize()
            )
        } else {
            Text(
                text = "No PDF loaded",
                modifier = Modifier.align(Alignment.Center)
            )
        }
    }
}
