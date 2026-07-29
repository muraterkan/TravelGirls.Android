package com.travelgirls.android.Application.Navigation.Graph

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.travelgirls.android.Application.Controllers.SettingsController
import com.travelgirls.android.Application.Navigation.TravelgirlsNavigator
import com.travelgirls.android.Application.Navigation.Routes.SplashRoutes
import com.travelgirls.android.Application.Session.UserSessionManager
import com.travelgirls.android.Application.Session.UserSessionState
import com.travelgirls.android.Application.Views.Home.ModeSelectionScreen
import com.travelgirls.android.businesslayer.Core.Enums.EApplicationLanguage

fun NavGraphBuilder.splashGraph(
    navigator: TravelgirlsNavigator,
    sessionState: UserSessionState,
    settingsController: SettingsController,
    userSessionManager: UserSessionManager
) {
    composable(SplashRoutes.ModeSelection) {
        val settingsState by settingsController.State.collectAsState()

        val languageId = when (sessionState.Language) {
            EApplicationLanguage.Turkish -> 1
            EApplicationLanguage.English -> 2
        }

        LaunchedEffect(languageId) {
            settingsController.GetLanguages(languageId)
        }

        ModeSelectionScreen(
            languages = settingsState.Languages,
            selectedLanguageId = languageId,
            isLanguageLoading = settingsState.IsLoadingLanguages,
            languageErrorMessage = settingsState.LanguageResult
                ?.takeIf { !it.Success }
                ?.Message,
            onLanguageSelected = { selectedLanguageId ->
                when (selectedLanguageId) {
                    1 -> userSessionManager.SetLanguage(EApplicationLanguage.Turkish)
                    2 -> userSessionManager.SetLanguage(EApplicationLanguage.English)
                }
            },
            onRetailClick = {
                navigator.navigateFromModeSelectionToRetail()
            },
            onWholesaleClick = {
                navigator.navigateFromModeSelectionToWholesale()
            },
            onRfqClick = {
                navigator.navigateToWholesaleRfqCreate()
            }
        )
    }
}