package dev.bhavna.techbrief
import dev.bhavna.techbrief.domain.*
import io.mockk.*
import kotlinx.coroutines.test.runTest
import org.junit.Test
class NewsUseCaseTest {
    private val repository = mockk<NewsRepository>()
    @Test fun refreshDelegatesToRepository() = runTest {
        coEvery { repository.refresh() } just Runs
        RefreshNews(repository)()
        coVerify(exactly = 1) { repository.refresh() }
    }
    @Test fun bookmarkingInvertsSavedFlag() = runTest {
        coEvery { repository.setSaved(7L, true) } just Runs
        SetBookmark(repository)(Article(7L, "Story", null, false))
        coVerify(exactly = 1) { repository.setSaved(7L, true) }
    }
}
