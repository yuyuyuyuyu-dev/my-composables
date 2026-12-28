package dev.yuyuyuyuyu.mycomposables.nonspec

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.runComposeUiTest
import com.mikepenz.aboutlibraries.Libs
import com.mikepenz.aboutlibraries.entity.Library
import dev.yuyuyuyuyu.mycomposables.MyScaffold
import dev.yuyuyuyuyu.mycomposables.SimpleTopAppBarTestTags
import kotlinx.coroutines.launch
import kotlin.test.Test
import kotlin.test.assertTrue

@OptIn(ExperimentalTestApi::class)
class MyScaffoldTest {
    private val libraries = Libs(libraries = emptyList(), licenses = emptySet())

    @Test
    fun `should call onSourceCodeButtonClick when the source code button is clicked`() =
        runComposeUiTest {
            // Arrange
            var isCalled = false
            setContent {
                MyScaffold(
                    title = "title",
                    libraries = libraries,
                    onSourceCodeButtonClick = { isCalled = true },
                ) {}
            }

            // Act
            onNodeWithTag(SimpleTopAppBarTestTags.MENU_BUTTON).performClick()
            onNodeWithTag(SimpleTopAppBarTestTags.SOURCE_CODE_BUTTON).performClick()

            // Assert
            assertTrue(isCalled)
        }

    @Test
    fun `should display the title it was given after navigating back to the main screen`() =
        runComposeUiTest {
            // Arrange
            setContent {
                MyScaffold(title = "title", libraries = libraries) {}
            }
            onNodeWithTag(SimpleTopAppBarTestTags.MENU_BUTTON).performClick()
            onNodeWithTag(SimpleTopAppBarTestTags.OPEN_SOURCE_LICENSES_BUTTON).performClick()

            // Act
            onNodeWithTag(SimpleTopAppBarTestTags.NAVIGATE_BACK_BUTTON).performClick()

            // Assert
            onNodeWithText("title").assertIsDisplayed()
        }

    @Test
    fun `should not display the source code button when onSourceCodeButtonClick is not given`() =
        runComposeUiTest {
            // Arrange
            setContent {
                MyScaffold(title = "title", libraries = libraries) {}
            }

            // Act
            onNodeWithTag(SimpleTopAppBarTestTags.MENU_BUTTON).performClick()

            // Assert
            onNodeWithTag(SimpleTopAppBarTestTags.SOURCE_CODE_BUTTON).assertDoesNotExist()
        }

    @Test
    fun `should display the description of a library on the open source licenses screen`() =
        runComposeUiTest {
            // Arrange
            val librariesWithDescription =
                Libs(
                    libraries =
                        listOf(
                            Library(
                                uniqueId = "com.example:library",
                                artifactVersion = "1.0.0",
                                name = "Library",
                                description = "What the library is for",
                                website = null,
                                developers = emptyList(),
                                organization = null,
                                scm = null,
                            ),
                        ),
                    licenses = emptySet(),
                )
            setContent {
                MyScaffold(title = "title", libraries = librariesWithDescription) {}
            }

            // Act
            onNodeWithTag(SimpleTopAppBarTestTags.MENU_BUTTON).performClick()
            onNodeWithTag(SimpleTopAppBarTestTags.OPEN_SOURCE_LICENSES_BUTTON).performClick()

            // Assert
            onNodeWithText("What the library is for").assertIsDisplayed()
        }

    @Test
    fun `should display a snackbar on the main screen`() =
        runComposeUiTest {
            // Arrange
            setContent {
                val snackbarHostState = remember { SnackbarHostState() }
                val coroutineScope = rememberCoroutineScope()
                MyScaffold(
                    title = "title",
                    libraries = libraries,
                    snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                ) { innerPadding ->
                    Button(
                        onClick = {
                            coroutineScope.launch {
                                snackbarHostState.showSnackbar(
                                    message = "snackbar message",
                                    duration = SnackbarDuration.Indefinite,
                                )
                            }
                        },
                        modifier = Modifier.padding(innerPadding),
                    ) { Text("show snackbar") }
                }
            }

            // Act
            onNodeWithText("show snackbar").performClick()

            // Assert
            onNodeWithText("snackbar message").assertIsDisplayed()
        }

    @Test
    fun `should keep displaying a snackbar after navigating to the open source licenses screen`() =
        runComposeUiTest {
            // Arrange
            setContent {
                val snackbarHostState = remember { SnackbarHostState() }
                val coroutineScope = rememberCoroutineScope()
                MyScaffold(
                    title = "title",
                    libraries = libraries,
                    snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                ) { innerPadding ->
                    Button(
                        onClick = {
                            coroutineScope.launch {
                                snackbarHostState.showSnackbar(
                                    message = "snackbar message",
                                    duration = SnackbarDuration.Indefinite,
                                )
                            }
                        },
                        modifier = Modifier.padding(innerPadding),
                    ) { Text("show snackbar") }
                }
            }
            onNodeWithText("show snackbar").performClick()

            // Act
            onNodeWithTag(SimpleTopAppBarTestTags.MENU_BUTTON).performClick()
            onNodeWithTag(SimpleTopAppBarTestTags.OPEN_SOURCE_LICENSES_BUTTON).performClick()

            // Assert
            onNodeWithText("snackbar message").assertIsDisplayed()
        }
}
