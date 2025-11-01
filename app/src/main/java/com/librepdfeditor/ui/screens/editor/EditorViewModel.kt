package com.librepdfeditor.ui.screens.editor

import android.content.Context
import android.net.Uri
import android.widget.Toast
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tom_roush.pdfbox.pdmodel.PDDocument
import com.tom_roush.pdfbox.pdmodel.PDPage
import com.tom_roush.pdfbox.pdmodel.PDPageContentStream
import com.tom_roush.pdfbox.pdmodel.common.PDRectangle
import com.tom_roush.pdfbox.pdmodel.font.PDType1Font
import com.tom_roush.pdfbox.pdmodel.graphics.color.PDColor
import com.tom_roush.pdfbox.pdmodel.graphics.color.PDDeviceRGB
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

class EditorViewModel : ViewModel() {
    var pdfDocument = mutableStateOf<PDDocument?>(null)
    var currentPage = mutableStateOf<Int?>(null)
    var totalPages = mutableStateOf<Int?>(null)
    var pdfFile = mutableStateOf<File?>(null)
    var isLoading = mutableStateOf(false)

    private val undoStack = mutableListOf<EditorAction>()
    private val redoStack = mutableListOf<EditorAction>()

    fun loadPdf(context: Context, uri: Uri) {
        viewModelScope.launch {
            isLoading.value = true
            try {
                withContext(Dispatchers.IO) {
                    val inputStream = context.contentResolver.openInputStream(uri)
                    val tempFile = File(context.cacheDir, "temp_pdf.pdf")
                    inputStream?.use { input ->
                        FileOutputStream(tempFile).use { output ->
                            input.copyTo(output)
                        }
                    }

                    pdfDocument.value = PDDocument.load(tempFile)
                    pdfFile.value = tempFile
                    totalPages.value = pdfDocument.value?.numberOfPages ?: 0
                    currentPage.value = 0
                }
            } catch (e: Exception) {
                e.printStackTrace()
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Error loading PDF: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            } finally {
                isLoading.value = false
            }
        }
    }

    fun savePdf(context: Context) {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    pdfDocument.value?.let { doc ->
                        pdfFile.value?.let { file ->
                            doc.save(file)
                        }
                    }
                }
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "PDF saved successfully", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Error saving PDF: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    fun exportPdf(context: Context) {
        // Implement export functionality
        Toast.makeText(context, "Export functionality coming soon", Toast.LENGTH_SHORT).show()
    }

    fun addText(text: String, x: Float, y: Float, pageIndex: Int) {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    pdfDocument.value?.let { doc ->
                        val page = doc.getPage(pageIndex)
                        PDPageContentStream(doc, page, PDPageContentStream.AppendMode.APPEND, true).use { contentStream ->
                            contentStream.beginText()
                            contentStream.setFont(PDType1Font.HELVETICA, 12f)
                            contentStream.newLineAtOffset(x, y)
                            contentStream.showText(text)
                            contentStream.endText()
                        }
                    }
                }
                undoStack.add(EditorAction.AddText(text, x, y, pageIndex))
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun addHighlight(x: Float, y: Float, width: Float, height: Float, pageIndex: Int) {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    pdfDocument.value?.let { doc ->
                        val page = doc.getPage(pageIndex)
                        PDPageContentStream(doc, page, PDPageContentStream.AppendMode.APPEND, true).use { contentStream ->
                            contentStream.setNonStrokingColor(PDColor(floatArrayOf(1f, 1f, 0f), PDDeviceRGB.INSTANCE))
                            contentStream.addRect(x, y, width, height)
                            contentStream.fill()
                        }
                    }
                }
                undoStack.add(EditorAction.AddHighlight(x, y, width, height, pageIndex))
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun rotatePage(pageIndex: Int, degrees: Int) {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    pdfDocument.value?.let { doc ->
                        val page = doc.getPage(pageIndex)
                        page.rotation = (page.rotation + degrees) % 360
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun deletePage(pageIndex: Int) {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    pdfDocument.value?.let { doc ->
                        doc.removePage(pageIndex)
                        totalPages.value = doc.numberOfPages
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun addPage() {
        viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    pdfDocument.value?.let { doc ->
                        doc.addPage(PDPage(PDRectangle.A4))
                        totalPages.value = doc.numberOfPages
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun undo() {
        if (undoStack.isNotEmpty()) {
            val action = undoStack.removeAt(undoStack.size - 1)
            redoStack.add(action)
            // Implement undo logic
        }
    }

    fun redo() {
        if (redoStack.isNotEmpty()) {
            val action = redoStack.removeAt(redoStack.size - 1)
            undoStack.add(action)
            // Implement redo logic
        }
    }

    override fun onCleared() {
        super.onCleared()
        pdfDocument.value?.close()
    }
}

sealed class EditorAction {
    data class AddText(val text: String, val x: Float, val y: Float, val pageIndex: Int) : EditorAction()
    data class AddHighlight(val x: Float, val y: Float, val width: Float, val height: Float, val pageIndex: Int) : EditorAction()
    data class AddImage(val imagePath: String, val x: Float, val y: Float, val pageIndex: Int) : EditorAction()
}
