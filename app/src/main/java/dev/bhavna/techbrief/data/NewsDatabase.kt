package dev.bhavna.techbrief.data
import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "articles")
data class ArticleEntity(@PrimaryKey val id: Long, val title: String, val url: String?, val saved: Boolean = false)

@Dao
abstract class ArticleDao {
    @Query("SELECT * FROM articles ORDER BY id DESC")
    abstract fun observe(): Flow<List<ArticleEntity>>
    @Query("SELECT * FROM articles WHERE saved = 1")
    abstract suspend fun bookmarks(): List<ArticleEntity>
    @Query("DELETE FROM articles WHERE saved = 0")
    abstract suspend fun deleteUnsaved()
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    abstract suspend fun insert(items: List<ArticleEntity>)
    @Query("UPDATE articles SET saved = :saved WHERE id = :id")
    abstract suspend fun setSaved(id: Long, saved: Boolean)
    @Transaction
    open suspend fun replaceFeed(items: List<ArticleEntity>) {
        deleteUnsaved()
        insert(items)
    }
}
@Database(entities = [ArticleEntity::class], version = 1, exportSchema = false)
abstract class NewsDatabase : RoomDatabase() {
    abstract fun articles(): ArticleDao
}
