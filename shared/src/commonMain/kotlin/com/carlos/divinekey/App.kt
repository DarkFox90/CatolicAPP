package com.carlos.divinekey

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.carlos.divinekey.navigation.AppNavHost
import com.carlos.divinekey.ui.components.AppScaffold
import com.carlos.divinekey.ui.theme.CatolicAppTheme

@Composable
fun App() {
    CatolicAppTheme {
        val navController = rememberNavController()
        AppScaffold(navController = navController) { innerPadding ->
            AppNavHost(
                navController = navController,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}