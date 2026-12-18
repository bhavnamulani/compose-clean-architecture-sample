package dev.bhavna.techbrief.data
import retrofit2.http.GET
import retrofit2.http.Query

data class StoryDto(val objectID: String?, val title: String?, val url: String?)
data class SearchResponse(val hits: List<StoryDto> = emptyList())
interface NewsApi {
    @GET("api/v1/search_by_date")
    suspend fun recent(@Query("tags") tags: String = "story", @Query("hitsPerPage") limit: Int = 30): SearchResponse
}
