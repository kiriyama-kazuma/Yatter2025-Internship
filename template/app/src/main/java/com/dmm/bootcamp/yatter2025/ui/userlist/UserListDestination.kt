package com.dmm.bootcamp.yatter2025.ui.userlist

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.NavType
import com.dmm.bootcamp.yatter2025.common.navigation.Destination

class UserListDestination(
    private val listType: UserListType,
    private val targetUsername: String
) : Destination("$ROUTE_BASE/${listType.name.lowercase()}/$targetUsername") {
    
    companion object {
        private const val ROUTE_BASE = "userlist"
        private const val ROUTE_WITH_PARAMS = "$ROUTE_BASE/{listType}/{targetUsername}"

        fun createNode(builder: NavGraphBuilder) {
            builder.composable(
                route = ROUTE_WITH_PARAMS,
                arguments = listOf(
                    navArgument("listType") {
                        type = NavType.StringType
                    },
                    navArgument("targetUsername") {
                        type = NavType.StringType
                    }
                )
            ) { backStackEntry ->
                val listTypeString = backStackEntry.arguments?.getString("listType") ?: ""
                val targetUsername = backStackEntry.arguments?.getString("targetUsername") ?: ""
                
                val listType = when (listTypeString.uppercase()) {
                    "FOLLOWING" -> UserListType.FOLLOWING
                    "FOLLOWERS" -> UserListType.FOLLOWERS
                    else -> UserListType.FOLLOWING
                }
                
                UserListPage(
                    listType = listType,
                    targetUsername = targetUsername
                )
            }
        }
    }
}