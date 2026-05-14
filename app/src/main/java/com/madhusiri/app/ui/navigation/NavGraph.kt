package com.madhusiri.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.madhusiri.app.ui.screens.AddHiveScreen
import com.madhusiri.app.ui.screens.BeeFriendlyTipsScreen
import com.madhusiri.app.ui.screens.CreateSprayAlertScreen
import com.madhusiri.app.ui.screens.DashboardScreen
import com.madhusiri.app.ui.screens.HealthCheckScreen
import com.madhusiri.app.ui.screens.HiveDetailScreen
import com.madhusiri.app.ui.screens.HiveMapScreen
import com.madhusiri.app.ui.screens.SplashScreen
import com.madhusiri.app.ui.screens.SprayAlertListScreen

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Dashboard : Screen("dashboard")
    data object HiveMap : Screen("hive_map")
    data object AddHive : Screen("add_hive")
    data object HiveDetail : Screen("hive_detail/{hiveId}") {
        fun createRoute(hiveId: Int) = "hive_detail/$hiveId"
    }
    data object HealthCheck : Screen("health_check/{hiveId}") {
        fun createRoute(hiveId: Int) = "health_check/$hiveId"
    }
    data object SprayAlertList : Screen("spray_alerts")
    data object CreateSprayAlert : Screen("create_spray_alert")
    data object BeeFriendlyTips : Screen("bee_friendly_tips")
}

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onSplashComplete = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Dashboard.route) {
            DashboardScreen(
                onNavigateToMap = { navController.navigate(Screen.HiveMap.route) },
                onNavigateToAlerts = { navController.navigate(Screen.SprayAlertList.route) },
                onNavigateToTips = { navController.navigate(Screen.BeeFriendlyTips.route) },
                onNavigateToAddHive = { navController.navigate(Screen.AddHive.route) },
                onNavigateToHiveDetail = { hiveId ->
                    navController.navigate(Screen.HiveDetail.createRoute(hiveId))
                }
            )
        }

        composable(Screen.HiveMap.route) {
            HiveMapScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToHiveDetail = { hiveId ->
                    navController.navigate(Screen.HiveDetail.createRoute(hiveId))
                }
            )
        }

        composable(Screen.AddHive.route) {
            AddHiveScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.HiveDetail.route,
            arguments = listOf(navArgument("hiveId") { type = NavType.IntType })
        ) { backStackEntry ->
            val hiveId = backStackEntry.arguments?.getInt("hiveId") ?: return@composable
            HiveDetailScreen(
                hiveId = hiveId,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToHealthCheck = { id ->
                    navController.navigate(Screen.HealthCheck.createRoute(id))
                }
            )
        }

        composable(
            route = Screen.HealthCheck.route,
            arguments = listOf(navArgument("hiveId") { type = NavType.IntType })
        ) { backStackEntry ->
            val hiveId = backStackEntry.arguments?.getInt("hiveId") ?: return@composable
            HealthCheckScreen(
                hiveId = hiveId,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.SprayAlertList.route) {
            SprayAlertListScreen(
                onNavigateBack = { navController.popBackStack() },
                onCreateAlert = { navController.navigate(Screen.CreateSprayAlert.route) }
            )
        }

        composable(Screen.CreateSprayAlert.route) {
            CreateSprayAlertScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.BeeFriendlyTips.route) {
            BeeFriendlyTipsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
