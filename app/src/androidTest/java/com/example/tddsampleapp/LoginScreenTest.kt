package com.example.tddsampleapp

import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.hasText
import com.example.tddsampleapp.ui.theme.TDDSampleAppTheme
import org.junit.Rule
import org.junit.Test

class LoginScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun whenUserEntersUsername_usernameFieldUpdates() {
        // Given - Set up the login screen
        composeTestRule.setContent {
            TDDSampleAppTheme {
                LoginScreen()
            }
        }

        // When - User enters username
        val testUsername = "testuser123"
        composeTestRule
            .onNodeWithTag("username_field")
            .performTextInput(testUsername)

        // Then - Username field should display the entered text
        composeTestRule
            .onNodeWithTag("username_field")
            .assert(hasText(testUsername))
    }

    @Test
    fun whenUserEntersEmptyUsername_usernameFieldIsEmpty() {
        // Given - Set up the login screen
        composeTestRule.setContent {
            TDDSampleAppTheme {
                LoginScreen()
            }
        }

        // When - User enters empty username (clears field)
        composeTestRule
            .onNodeWithTag("username_field")
            .performTextInput("")

        // Then - Username field should be empty
        composeTestRule
            .onNodeWithTag("username_field")
            .assert(hasText(""))
    }

    @Test
    fun whenUserEntersSpecialCharacters_usernameFieldUpdatesCorrectly() {
        // Given - Set up the login screen
        composeTestRule.setContent {
            TDDSampleAppTheme {
                LoginScreen()
            }
        }

        // When - User enters username with special characters
        val testUsername = "user@domain.com"
        composeTestRule
            .onNodeWithTag("username_field")
            .performTextInput(testUsername)

        // Then - Username field should display the entered text
        composeTestRule
            .onNodeWithTag("username_field")
            .assert(hasText(testUsername))
    }

    @Test
    fun whenUserEntersPassword_passwordFieldUpdates() {
        // Given - Set up the login screen
        composeTestRule.setContent {
            TDDSampleAppTheme {
                LoginScreen()
            }
        }

        // When - User enters password
        val testPassword = "mypassword123"
        composeTestRule
            .onNodeWithTag("password_field")
            .performTextInput(testPassword)

        // Then - Password field should display the entered text
        composeTestRule
            .onNodeWithTag("password_field")
            .assert(hasText(testPassword))
    }
}
