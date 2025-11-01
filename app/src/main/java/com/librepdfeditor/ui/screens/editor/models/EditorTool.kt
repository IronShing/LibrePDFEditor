package com.librepdfeditor.ui.screens.editor.models

enum class EditorTool {
    SELECT,
    HIGHLIGHT,
    UNDERLINE,
    STRIKETHROUGH,
    DRAW,
    TEXT,
    IMAGE,
    ERASER,
    SIGNATURE
}

data class AnnotationColor(
    val name: String,
    val red: Float,
    val green: Float,
    val blue: Float,
    val alpha: Float = 0.5f
) {
    companion object {
        val YELLOW = AnnotationColor("Yellow", 1f, 1f, 0f)
        val GREEN = AnnotationColor("Green", 0f, 1f, 0f)
        val BLUE = AnnotationColor("Blue", 0f, 1f, 1f)
        val RED = AnnotationColor("Red", 1f, 0f, 0f)
        val ORANGE = AnnotationColor("Orange", 1f, 0.65f, 0f)

        val DEFAULT_COLORS = listOf(YELLOW, GREEN, BLUE, RED, ORANGE)
    }
}
