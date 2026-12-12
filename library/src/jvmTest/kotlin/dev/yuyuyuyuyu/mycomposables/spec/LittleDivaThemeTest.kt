package dev.yuyuyuyuyu.mycomposables.spec

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.v2.runDesktopComposeUiTest
import androidx.compose.ui.unit.dp
import dev.yuyuyuyuyu.mycomposables.LittleDivaTheme
import io.github.takahirom.roborazzi.captureRoboImage
import kotlin.test.Test

@OptIn(ExperimentalTestApi::class)
class LittleDivaThemeTest {
    @Test
    fun `should look like Wonderland in the light theme`() =
        runDesktopComposeUiTest(width = SPECIMEN_WIDTH, height = SPECIMEN_HEIGHT) {
            // Arrange
            setContent {
                LittleDivaTheme(darkTheme = false) {
                    ThemeSpecimen()
                }
            }

            // Assert
            onRoot().captureRoboImage(filePath = "src/jvmTest/screenshots/LittleDivaTheme_wonderland.png")
        }

    @Test
    fun `should look like the galaxy in the dark theme`() =
        runDesktopComposeUiTest(width = SPECIMEN_WIDTH, height = SPECIMEN_HEIGHT) {
            // Arrange
            setContent {
                LittleDivaTheme(darkTheme = true) {
                    ThemeSpecimen()
                }
            }

            // Assert
            onRoot().captureRoboImage(filePath = "src/jvmTest/screenshots/LittleDivaTheme_galaxy.png")
        }

    private companion object {
        const val SPECIMEN_WIDTH = 420
        const val SPECIMEN_HEIGHT = 650
    }
}

@Composable
private fun ThemeSpecimen() {
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.padding(all = 16.dp),
            verticalArrangement = Arrangement.spacedBy(space = 12.dp),
        ) {
            Text(text = "見出し Headline", style = MaterialTheme.typography.headlineMedium)
            Text(text = "タイトル Title", style = MaterialTheme.typography.titleMedium)
            Text(text = "本文のテキストです。Body text.", style = MaterialTheme.typography.bodyMedium)
            Text(text = "ラベル Label", style = MaterialTheme.typography.labelLarge)
            Text(
                text = "エラー Error",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium,
            )
            Row(horizontalArrangement = Arrangement.spacedBy(space = 8.dp)) {
                Button(onClick = {}) { Text(text = "ボタン") }
                FilledTonalButton(onClick = {}) { Text(text = "トーン") }
                OutlinedButton(onClick = {}) { Text(text = "枠線") }
                TextButton(onClick = {}) { Text(text = "テキスト") }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(space = 8.dp)) {
                Button(onClick = {}) { Text(text = "Button") }
                FilledTonalButton(onClick = {}) { Text(text = "Tonal") }
                OutlinedButton(onClick = {}) { Text(text = "Outlined") }
                TextButton(onClick = {}) { Text(text = "Text") }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(space = 8.dp)) {
                FilterChip(selected = true, onClick = {}, label = { Text(text = "選択中") })
                FilterChip(selected = false, onClick = {}, label = { Text(text = "未選択") })
            }
            Row(horizontalArrangement = Arrangement.spacedBy(space = 8.dp)) {
                FilterChip(selected = true, onClick = {}, label = { Text(text = "Selected") })
                FilterChip(selected = false, onClick = {}, label = { Text(text = "Unselected") })
            }
            Row(horizontalArrangement = Arrangement.spacedBy(space = 8.dp)) {
                Switch(checked = true, onCheckedChange = {})
                Switch(checked = false, onCheckedChange = {})
                Checkbox(checked = true, onCheckedChange = {})
                FloatingActionButton(onClick = {}) {
                    Icon(imageVector = Icons.Filled.Add, contentDescription = null)
                }
            }
            OutlinedTextField(value = "入力 Input", onValueChange = {}, label = { Text(text = "ラベル Label") })
            Card {
                Text(
                    text = "カードの中身 Card content",
                    modifier = Modifier.padding(all = 16.dp),
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
        }
    }
}
