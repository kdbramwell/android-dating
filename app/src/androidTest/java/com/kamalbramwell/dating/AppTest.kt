package com.kamalbramwell.dating

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import com.kamalbramwell.dating.splash.SplashScreenTestTag
import org.junit.Rule
import kotlin.test.Test

/**
 * Checks that the navigation flows in the app are correct.
 */
class AppTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun app_launches() {
        // Check app launches at the correct destination
        composeTestRule.onNodeWithTag(SplashScreenTestTag).assertIsDisplayed()
    }
}