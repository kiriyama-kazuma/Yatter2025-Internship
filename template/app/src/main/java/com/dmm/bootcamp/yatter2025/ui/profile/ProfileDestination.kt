package com.dmm.bootcamp.yatter2025.ui.profile

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.dmm.bootcamp.yatter2025.common.navigation.Destination

class ProfileDestination : Destination(ROUTE) {
    companion object {
        private const val ROUTE = "profile"

        fun createNode(builder: NavGraphBuilder) {
            builder.composable(ROUTE) {
                ProfilePage()
            }
        }
    }
}