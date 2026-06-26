import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

private const val TestUri = "https://example.com"

fun main() = application {
  Window(
    onCloseRequest = ::exitApplication,
    title = "LocalUriHandler reproducer",
  ) {
    val uriHandler = LocalUriHandler.current
    LaunchedEffect(Unit) {
      try {
        uriHandler.openUri(TestUri)
      } catch (error: Throwable) {
        error.printStackTrace()
      }
    }
  }
}
