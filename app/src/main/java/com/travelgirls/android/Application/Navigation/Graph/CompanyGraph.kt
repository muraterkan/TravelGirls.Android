package com.travelgirls.android.Application.Navigation.Graph

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.travelgirls.android.Application.Navigation.TravelgirlsNavigator
import com.travelgirls.android.Application.Navigation.Routes.CompanyRoutes
import com.travelgirls.android.Application.Navigation.Routes.WholesaleRoutes
import com.travelgirls.android.Application.Views.Company.CompanyDetailScreen
import com.travelgirls.android.Application.Views.Company.CompanyHomeScreen
import com.travelgirls.android.Application.Views.Company.CompanyListScreen
import com.travelgirls.android.Application.Views.Company.CompanyProductsScreen
import com.travelgirls.android.Application.Views.Company.CompanyContactScreen

fun NavGraphBuilder.companyGraph(
    navigator: TravelgirlsNavigator
) {
    composable(CompanyRoutes.CompanyHome) {
        CompanyHomeScreen(
            onBackClick = { navigator.back() },
            onProfileClick = {
                navigator.navController.navigate(CompanyRoutes.CompanyDetail)
            },
            onProductsClick = {
                navigator.navController.navigate(CompanyRoutes.CompanyProducts)
            },
            onContactClick = {
                navigator.navController.navigate(CompanyRoutes.CompanyContact)
            }
        )
    }

    composable(CompanyRoutes.CompanyProducts) {
        CompanyProductsScreen(
            onBackClick = { navigator.back() },
            onCompanyProfileClick = {
                navigator.navController.navigate(CompanyRoutes.CompanyDetail)
            },
            onCompanyContactClick = {
                navigator.navController.navigate(CompanyRoutes.CompanyContact)
            },
            onProductClick = {
                navigator.navController.navigate(WholesaleRoutes.ProductDetail)
            }
        )
    }

    composable(CompanyRoutes.CompanyContact) {
        CompanyContactScreen(
            onBackClick = { navigator.back() },
            onCompanyProfileClick = {
                navigator.navController.navigate(CompanyRoutes.CompanyDetail)
            },
            onCompanyProductsClick = {
                navigator.navController.navigate(CompanyRoutes.CompanyProducts)
            }
        )
    }

    composable(CompanyRoutes.CompanyList) {
        CompanyListScreen(
            onCompanyClick = {
                navigator.navController.navigate(CompanyRoutes.CompanyDetail)
            }
        )
    }

    composable(CompanyRoutes.CompanyDetail) {
       CompanyDetailScreen(
            onBackClick = { navigator.back() },
            onHomeClick = {
                navigator.navController.navigate(CompanyRoutes.CompanyHome)
            },
            onProductListClick = {
                navigator.navController.navigate(CompanyRoutes.CompanyProducts)
            },
            onMessageClick = {
                navigator.navController.navigate(CompanyRoutes.CompanyContact)
            },
            onContactClick = {
                navigator.navController.navigate(CompanyRoutes.CompanyContact)
            }
        )
    }
}


