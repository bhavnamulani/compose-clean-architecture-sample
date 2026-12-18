package dev.bhavna.techbrief.data
import dev.bhavna.techbrief.domain.Article
import dev.bhavna.techbrief.domain.NewsRepository
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class RoomNewsRepository @Inject constructor(private val api: NewsApi, private val dao: ArticleDao) : NewsRepository {
    override fun observe() = dao.observe().map { rows ->
        rows.map { Article(it.id, it.title, it.url, it.saved) }
    }
    override suspend fun refresh() {
        val fresh = api.recent().hits.mapNotNull { item ->
            val id = item.objectID?.toLongOrNull() ?: return@mapNotNull null
            val title = item.title?.takeIf { it.isNotBlank() } ?: return@mapNotNull null
            ArticleEntity(id, title, item.url)
        }
        dao.replaceFeed(fresh)
    }
    override suspend fun setSaved(id: Long, saved: Boolean) = dao.setSaved(id, saved)
}
