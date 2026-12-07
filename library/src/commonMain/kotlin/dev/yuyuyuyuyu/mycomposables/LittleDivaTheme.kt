package dev.yuyuyuyuyu.mycomposables

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import dev.yuyuyuyuyu.mycomposables.generated.resources.KaiseiDecol_Medium
import dev.yuyuyuyuyu.mycomposables.generated.resources.Res
import dev.yuyuyuyuyu.mycomposables.generated.resources.ZenMaruGothic_Bold
import dev.yuyuyuyuyu.mycomposables.generated.resources.ZenMaruGothic_Regular
import dev.yuyuyuyuyu.mycomposables.generated.resources.ZenOldMincho_Medium
import org.jetbrains.compose.resources.Font

@Suppress("unused")
@Composable
fun LittleDivaTheme(content: @Composable () -> Unit) {
    val isDark = isSystemInDarkTheme()
    MaterialTheme(
        colorScheme = if (isDark) littleDivaStarlitColorScheme else littleDivaWonderlandColorScheme,
        typography =
            littleDivaTypography(
                headingFontFamily =
                    FontFamily(
                        Font(
                            resource = if (isDark) Res.font.KaiseiDecol_Medium else Res.font.ZenOldMincho_Medium,
                            weight = FontWeight.Medium,
                        ),
                    ),
                bodyFontFamily =
                    FontFamily(
                        Font(resource = Res.font.ZenMaruGothic_Regular, weight = FontWeight.Normal),
                        Font(resource = Res.font.ZenMaruGothic_Bold, weight = FontWeight.Bold),
                    ),
            ),
        content = content,
    )
}

private fun littleDivaTypography(
    headingFontFamily: FontFamily,
    bodyFontFamily: FontFamily,
): Typography {
    val materialDefaults = Typography()

    fun TextStyle.asHeading() = copy(fontFamily = headingFontFamily, fontWeight = FontWeight.Medium)

    fun TextStyle.asBody() = copy(fontFamily = bodyFontFamily)

    fun TextStyle.asLabel() = copy(fontFamily = bodyFontFamily, fontWeight = FontWeight.Bold)

    return materialDefaults.copy(
        displayLarge = materialDefaults.displayLarge.asHeading(),
        displayMedium = materialDefaults.displayMedium.asHeading(),
        displaySmall = materialDefaults.displaySmall.asHeading(),
        headlineLarge = materialDefaults.headlineLarge.asHeading(),
        headlineMedium = materialDefaults.headlineMedium.asHeading(),
        headlineSmall = materialDefaults.headlineSmall.asHeading(),
        titleLarge = materialDefaults.titleLarge.asHeading(),
        titleMedium = materialDefaults.titleMedium.asHeading(),
        titleSmall = materialDefaults.titleSmall.asHeading(),
        bodyLarge = materialDefaults.bodyLarge.asBody(),
        bodyMedium = materialDefaults.bodyMedium.asBody(),
        bodySmall = materialDefaults.bodySmall.asBody(),
        labelLarge = materialDefaults.labelLarge.asLabel(),
        labelMedium = materialDefaults.labelMedium.asLabel(),
        labelSmall = materialDefaults.labelSmall.asLabel(),
    )
}
