package com.dmm.bootcamp.yatter2025.ui.yweetdetail

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.dmm.bootcamp.yatter2025.common.navigation.Destination

class YweetDetailDestination(
    private val yweetId: String,
) : Destination(ROUTE) {
    
    override fun buildRoute(): String {
        return "$ROUTE_PATH?$KEY_YWEET_ID=$yweetId"
    }
    
    companion object {
        private const val ROUTE_PATH = "yweetDetail"
        private const val KEY_YWEET_ID = "yweetId"
        private const val ROUTE = "$ROUTE_PATH?$KEY_YWEET_ID={$KEY_YWEET_ID}"

        fun createNode(builder: NavGraphBuilder) {
            builder.composable(
                route = ROUTE,
                arguments = listOf(
                    navArgument(KEY_YWEET_ID) {
                        type = NavType.StringType
                    }
                ),
            ) { backStackEntry ->
                val yweetId = requireNotNull(backStackEntry.arguments?.getString(KEY_YWEET_ID))
                YweetDetailPage(yweetId = yweetId)
            }
        }
    }
} 