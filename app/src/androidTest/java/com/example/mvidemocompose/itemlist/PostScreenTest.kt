package com.example.mvidemocompose.itemlist

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import kotlinx.coroutines.runBlocking
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PostScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun posts_are_displayed_after_fetch() {
        val viewModel = TestPostViewModel()

        composeTestRule.setContent {
            PostScreen(
                viewModel = viewModel,
                onNavigateToDetail = {}
            )
        }

        // Wait for posts to load
        composeTestRule.waitUntil {
            viewModel.state.value.posts.isNotEmpty()
        }

        // Check first post is displayed
        composeTestRule.onNodeWithText("First").assertIsDisplayed()
        composeTestRule.onNodeWithText("Second").assertIsDisplayed()
    }

    @Test
    fun navigate_effect_triggers_callback() {
        val viewModel = TestPostViewModel()
        var navigatedId: Int? = null

        composeTestRule.setContent {
            PostScreen(
                viewModel = viewModel,
                onNavigateToDetail = { id -> navigatedId = id }
            )
        }

        // Send effect manually
        runBlocking {
            viewModel.emitEffect(PostEffect.NavigateToDetail(99))
        }

        composeTestRule.waitUntil { navigatedId != null }

        assertEquals(99, navigatedId)
    }
}
