package dev.yuyuyuyuyu.mycomposables.nonspec

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.runComposeUiTest
import dev.yuyuyuyuyu.mycomposables.LittleDivaTheme
import dev.yuyuyuyuyu.mycomposables.littleDivaStarlitColorScheme
import dev.yuyuyuyuyu.mycomposables.littleDivaWonderlandColorScheme
import kotlin.test.Test
import kotlin.test.assertSame

@OptIn(ExperimentalTestApi::class)
class LittleDivaThemeTest {
    @Test
    fun `should display the content it was given`() =
        runComposeUiTest {
            // Arrange
            setContent {
                LittleDivaTheme {
                    Text("content")
                }
            }

            // Assert
            onNodeWithText("content").assertIsDisplayed()
        }

    @Test
    fun `should give the content the color scheme that matches the system theme`() =
        runComposeUiTest {
            // Arrange
            var isSystemInDarkTheme: Boolean? = null
            var colorSchemeGivenToContent: ColorScheme? = null

            // Act
            setContent {
                LittleDivaTheme {
                    isSystemInDarkTheme = isSystemInDarkTheme()
                    colorSchemeGivenToContent = MaterialTheme.colorScheme
                }
            }
            waitForIdle()

            // Assert
            assertSame(
                if (isSystemInDarkTheme == true) littleDivaStarlitColorScheme else littleDivaWonderlandColorScheme,
                colorSchemeGivenToContent,
            )
        }
}
