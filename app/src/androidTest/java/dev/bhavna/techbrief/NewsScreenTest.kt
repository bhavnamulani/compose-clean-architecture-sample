package dev.bhavna.techbrief
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.*
import androidx.compose.material3.MaterialTheme
import dev.bhavna.techbrief.domain.Article
import dev.bhavna.techbrief.presentation.*
import org.junit.Rule
import org.junit.Test
import org.junit.Assert.assertEquals

class NewsScreenTest {
    @get:Rule val compose = createComposeRule()
    @Test fun bookmarkButtonForwardsSelectedArticle() {
        val article = Article(1L, "A new Kotlin release", null, false)
        var clicked: Article? = null
        compose.setContent {
            MaterialTheme { NewsScreen(NewsUiState(listOf(article)), false, {}, { clicked = it }, {}) }
        }
        compose.onNodeWithText("A new Kotlin release").assertIsDisplayed()
        compose.onNodeWithText("Bookmark", substring = false).performClick()
        compose.runOnIdle { assertEquals(article, clicked) }
    }
}
