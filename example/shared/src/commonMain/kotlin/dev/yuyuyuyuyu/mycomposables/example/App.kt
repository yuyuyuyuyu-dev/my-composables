package dev.yuyuyuyuyu.mycomposables.example

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mikepenz.aboutlibraries.ui.compose.produceLibraries
import dev.yuyuyuyuyu.mycomposables.LittleDivaTheme
import dev.yuyuyuyuyu.mycomposables.MyMaterialTheme
import dev.yuyuyuyuyu.mycomposables.MyScaffold
import dev.yuyuyuyuyu.mycomposables.SimpleTopAppBar
import kotlinx.coroutines.launch
import mycomposablesexample.shared.generated.resources.Res

// The theme is a parameter so that androidApp can also run the sample under
// MyMaterialDynamicTheme, which the library publishes for Android only.
@Composable
fun App(
    modifier: Modifier = Modifier,
    theme: @Composable (content: @Composable () -> Unit) -> Unit = { MyMaterialTheme(it) },
    platformToggles: @Composable () -> Unit = {},
) {
    var navigateBackIsPossible by rememberSaveable { mutableStateOf(true) }
    var sourceCodeEntryIsShown by rememberSaveable { mutableStateOf(true) }
    var lastClickedButton by rememberSaveable { mutableStateOf("none") }
    var littleDivaThemeIsUsed by rememberSaveable { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    val appliedTheme: @Composable (content: @Composable () -> Unit) -> Unit =
        if (littleDivaThemeIsUsed) {
            { LittleDivaTheme(content = it) }
        } else {
            theme
        }

    // The list is generated for this module by the AboutLibraries Gradle plugin,
    // so it describes the sample's own dependencies.
    val libraries by produceLibraries {
        Res.readBytes("files/aboutlibraries.json").decodeToString()
    }

    appliedTheme {
        // Both labels are left at their defaults here. The bar in the content
        // passes its own.
        MyScaffold(
            title = "MyComposables",
            libraries = libraries,
            modifier = modifier,
            onSourceCodeButtonClick =
                if (sourceCodeEntryIsShown) {
                    { lastClickedButton = "source code" }
                } else {
                    null
                },
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        ) { innerPadding ->
            SampleContent(
                lastClickedButton = lastClickedButton,
                navigateBackIsPossible = navigateBackIsPossible,
                onButtonClick = { lastClickedButton = it },
                onShowSnackbarButtonClick = {
                    coroutineScope.launch { snackbarHostState.showSnackbar(message = "Hello from a snackbar") }
                },
                modifier = Modifier.padding(innerPadding),
            ) {
                Toggle(
                    label = "navigateBackIsPossible",
                    checked = navigateBackIsPossible,
                    onCheckedChange = { navigateBackIsPossible = it },
                )
                Toggle(
                    label = "onSourceCodeButtonClick is set",
                    checked = sourceCodeEntryIsShown,
                    onCheckedChange = { sourceCodeEntryIsShown = it },
                )
                Toggle(
                    label = "LittleDivaTheme",
                    checked = littleDivaThemeIsUsed,
                    onCheckedChange = { littleDivaThemeIsUsed = it },
                )
                platformToggles()
            }
        }
    }
}

@Composable
private fun SampleContent(
    lastClickedButton: String,
    navigateBackIsPossible: Boolean,
    onButtonClick: (String) -> Unit,
    onShowSnackbarButtonClick: () -> Unit,
    modifier: Modifier = Modifier,
    toggles: @Composable () -> Unit,
) {
    Column(
        modifier =
            modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text("Running on ${getPlatform().name}")
        Text("Last clicked: $lastClickedButton", style = MaterialTheme.typography.bodyLarge)

        toggles()

        Button(onClick = onShowSnackbarButtonClick) { Text("Show snackbar") }

        HorizontalDivider()

        Text("With labels and a modifier of its own", style = MaterialTheme.typography.titleMedium)
        SimpleTopAppBar(
            title = "Custom labels",
            navigateBackIsPossible = navigateBackIsPossible,
            onNavigateBackButtonClick = { onButtonClick("navigate back (custom)") },
            onOpenSourceLicensesButtonClick = { onButtonClick("open source licenses (custom)") },
            modifier = Modifier.fillMaxWidth(),
            openSourceLicensesButtonLabel = { Text("Licenses") },
            sourceCodeButtonLabel = { Text("Source") },
            onSourceCodeButtonClick = { onButtonClick("source code (custom)") },
        )
    }
}

@Composable
private fun Toggle(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(label)
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
@Preview
fun AppPreview() {
    App()
}
