package com.mv.showstream

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.espresso.Espresso.closeSoftKeyboard
import org.junit.Rule
import org.junit.Test

class ChowStreamTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @OptIn(ExperimentalTestApi::class)

    // CS07: comprobamos que el login permite acceder al listado.
    @Test
    fun loginValidoNavegaAlCatalogo() {

        // Esperamos a que termine el SplashScreen.
        composeTestRule.mainClock.advanceTimeBy(2500)

        // Introducimos las credenciales.
        composeTestRule.onNodeWithText("Email")
            .performTextInput("admin@lasalle.es")

        composeTestRule.onNodeWithText("Contraseña")
            .performTextInput("admin1234")

        closeSoftKeyboard()

        // Pulsamos el botón de inicio de sesión.
        composeTestRule.onNodeWithText("Iniciar sesión")
            .performClick()

        // Esperamos la respuesta de la API.
        composeTestRule.waitUntil(30000) {
            composeTestRule.onAllNodesWithText("Cerrar sesión")
                .fetchSemanticsNodes().isNotEmpty()
        }

        // Comprobamos que estamos en el catálogo.
        composeTestRule.onNodeWithText("Cerrar sesión")
            .assertIsDisplayed()
    }


    // CS08: comprobamos el acceso al detalle de una serie.
    @OptIn(ExperimentalTestApi::class)
    @Test
    fun seleccionarSerieAbreDetalle() {

        composeTestRule.mainClock.advanceTimeBy(2500)

        // Esperamos al formulario o al catálogo.
        composeTestRule.waitUntilAtLeastOneExists(
            hasText("Email") or hasText("Cerrar sesión"),
            30000
        )

        // Si no tenemos una sesión iniciada, iniciamos sesión.
        if (composeTestRule.onAllNodesWithText("Email")
                .fetchSemanticsNodes().isNotEmpty()) {

            composeTestRule.onNodeWithText("Email")
                .performTextInput("admin@lasalle.es")

            composeTestRule.onNodeWithText("Contraseña")
                .performTextInput("admin1234")

            closeSoftKeyboard()

            composeTestRule.onNodeWithText("Iniciar sesión")
                .performClick()
        }

        // Esperamos a que aparezca la serie.
        composeTestRule.waitUntilAtLeastOneExists(
            hasText("Under the Dome"), 30000
        )

        // Seleccionamos la serie.
        composeTestRule.onNodeWithText("Under the Dome")
            .performClick()

        // Comprobamos que estamos en el detalle.
        composeTestRule.onNodeWithText("Volver")
            .assertIsDisplayed()

        composeTestRule.onNodeWithText("Under the Dome")
            .assertIsDisplayed()
    }
}