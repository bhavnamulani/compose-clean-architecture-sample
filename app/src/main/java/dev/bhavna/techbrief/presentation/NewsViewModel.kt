package dev.bhavna.techbrief.presentation
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.bhavna.techbrief.domain.*
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class NewsUiState(val items: List<Article> = emptyList(), val refreshing: Boolean = false, val error: String? = null)
@HiltViewModel
class NewsViewModel @Inject constructor(repository: NewsRepository, private val refreshNews: RefreshNews, private val bookmark: SetBookmark) : ViewModel() {
    private val refreshing = MutableStateFlow(false)
    private val error = MutableStateFlow<String?>(null)
    val state = combine(repository.observe(), refreshing, error) { items, busy, failure ->
        NewsUiState(items, busy, failure)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), NewsUiState())
    init { refresh() }
    fun refresh() {
        if (refreshing.value) return
        refreshing.value = true
        viewModelScope.launch {
            error.value = null
            try { refreshNews() }
            catch (e: CancellationException) { throw e }
            catch (e: Exception) { error.value = "Could not refresh. Cached stories remain available." }
            finally { refreshing.value = false }
        }
    }
    fun toggle(article: Article) {
        viewModelScope.launch {
            try { bookmark(article) }
            catch (e: CancellationException) { throw e }
            catch (e: Exception) { error.value = "Could not update bookmark." }
        }
    }
}
