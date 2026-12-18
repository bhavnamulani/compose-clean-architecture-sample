package dev.bhavna.techbrief.domain
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

data class Article(val id: Long, val title: String, val url: String?, val saved: Boolean)
interface NewsRepository {
    fun observe(): Flow<List<Article>>
    suspend fun refresh()
    suspend fun setSaved(id: Long, saved: Boolean)
}
class RefreshNews @Inject constructor(private val repository: NewsRepository) {
    suspend operator fun invoke() = repository.refresh()
}
class SetBookmark @Inject constructor(private val repository: NewsRepository) {
    suspend operator fun invoke(article: Article) = repository.setSaved(article.id, !article.saved)
}
