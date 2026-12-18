package dev.bhavna.techbrief.di
import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.Binds
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import dev.bhavna.techbrief.data.*
import dev.bhavna.techbrief.domain.NewsRepository
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module @InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides @Singleton fun client(): OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS).readTimeout(20, TimeUnit.SECONDS).build()
    @Provides @Singleton fun api(client: OkHttpClient): NewsApi = Retrofit.Builder()
        .baseUrl("https://hn.algolia.com/").client(client)
        .addConverterFactory(GsonConverterFactory.create()).build().create(NewsApi::class.java)
    @Provides @Singleton fun database(@ApplicationContext context: Context): NewsDatabase =
        Room.databaseBuilder(context, NewsDatabase::class.java, "news.db").build()
    @Provides fun dao(database: NewsDatabase) = database.articles()
}
@Module @InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds @Singleton abstract fun bind(impl: RoomNewsRepository): NewsRepository
}
