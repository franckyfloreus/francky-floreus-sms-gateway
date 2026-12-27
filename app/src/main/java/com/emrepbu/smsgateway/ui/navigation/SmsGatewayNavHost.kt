package com.emrepbu.smsgateway.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.emrepbu.smsgateway.ui.screens.*

@Composable
fun SmsGatewayNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = "sms_list",
        modifier = modifier
    ) {
        composable("sms_list") {
            Box(Modifier.fillMaxSize()) {
                SmsListScreen(
                    onNavigateToSettings = {
                        navController.navigate("settings")
                    }
                )
                Button(
                    onClick = { navController.navigate("transfer") },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 48.dp, end = 16.dp)
                ) {
                    Text("Transfè")
                }
            }
        }

        composable("transfer") {
            Box(Modifier.fillMaxSize()) {
                TransferScreen()
                Button(
                    onClick = navController::popBackStack,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(16.dp)
                ) {
                    Text("Retounen")
                }
            }
        }

        composable("settings") {
            SettingsScreen(
                onNavigateToFilterRules = {
                    navController.navigate("filter_rules")
                },
                onNavigateToEmailConfig = {
                    navController.navigate("email_config")
                },
                onNavigateToApiConfig = {
                    navController.navigate("api_config")
                },
                onBack = navController::popBackStack,
            )
        }

        composable("filter_rules") {
            FilterRuleListScreen(
                onNavigateToFilterRuleDetail = { ruleId ->
                    navController.navigate("filter_rule_detail/$ruleId")
                },
                onNavigateToAddRule = {
                    navController.navigate("filter_rule_detail/new")
                },
                onBack = navController::popBackStack,
            )
        }

        composable(
            route = "filter_rule_detail/{ruleId}",
            arguments = listOf(
                navArgument("ruleId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            val ruleId = backStackEntry.arguments?.getString("ruleId") ?: "new"
            FilterRuleDetailScreen(
                ruleId = ruleId,
                onSaved = navController::popBackStack,
                onBack = navController::popBackStack,
            )
        }

        composable("email_config") {
            EmailConfigScreen(
                onBack = navController::popBackStack,
            )
        }

        composable("api_config") {
            ApiConfigScreen(
                onBack = navController::popBackStack,
            )
        }
    }
}
