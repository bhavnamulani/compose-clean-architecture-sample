package dev.bhavna.techbrief.presentation
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.bhavna.techbrief.domain.Article

@Composable
fun NewsScreen(state: NewsUiState, savedOnly: Boolean, onRefresh: () -> Unit, onToggle: (Article) -> Unit, onNavigate: () -> Unit) {
    val visible = if (savedOnly) state.items.filter { it.saved } else state.items
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text(if (savedOnly) "Bookmarks" else "TechBrief", style = MaterialTheme.typography.headlineMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = onRefresh, enabled = !state.refreshing) { Text("Refresh") }
            OutlinedButton(onClick = onNavigate) { Text(if (savedOnly) "Feed" else "Bookmarks") }
        }
        if (state.refreshing) LinearProgressIndicator(Modifier.fillMaxWidth())
        state.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        if (visible.isEmpty() && !state.refreshing) Text(if (savedOnly) "No bookmarks yet" else "No stories available")
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(visible, key = { it.id }) { article ->
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp)) {
                        Text(article.title, style = MaterialTheme.typography.titleMedium)
                        TextButton(onClick = { onToggle(article) }) { Text(if (article.saved) "Remove bookmark" else "Bookmark") }
                    }
                }
            }
        }
    }
}
