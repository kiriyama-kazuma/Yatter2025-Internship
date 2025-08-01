package com.dmm.bootcamp.yatter2025.ui.profile

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.NavType
import com.dmm.bootcamp.yatter2025.common.navigation.Destination

class ProfileDestination(username: String? = null) : Destination(
    if (username != null) "$ROUTE_BASE/$username" else ROUTE_BASE
) {
    companion object {
        private const val ROUTE_BASE = "profile"
        private const val ROUTE_WITH_PARAM = "$ROUTE_BASE/{username}"

        fun createNode(builder: NavGraphBuilder) {
            // 自分のプロフィール用
            builder.composable(ROUTE_BASE) {
                ProfilePage()
            }
            
            // 他ユーザーのプロフィール用
            builder.composable(
                route = ROUTE_WITH_PARAM,
                arguments = listOf(
                    navArgument("username") {
                        type = NavType.StringType
                    }
                )
            ) { backStackEntry ->
                val username = backStackEntry.arguments?.getString("username") ?: ""
                ProfilePage(username = username)
            }
        }
    }
}