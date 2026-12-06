package dev.yuyuyuyuyu.mycomposables

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import dev.yuyuyuyuyu.createtypography.createTypographyFrom

@Suppress("unused")
@Composable
fun LittleDivaTheme(content: @Composable () -> Unit) =
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) littleDivaStarlitColorScheme else littleDivaWonderlandColorScheme,
        typography = createTypographyFrom(FontFamily.Serif),
        content = content,
    )
