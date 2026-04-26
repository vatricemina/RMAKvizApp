package ba.unsa.etf.kvizapp.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import ba.unsa.etf.kvizapp.ui.screen.FilterScreen
import ba.unsa.etf.kvizapp.ui.screen.KvizoviScreen
import ba.unsa.etf.kvizapp.viewmodel.KvizViewModel

object Routes {
    const val FILTER_SCREEN = "filter_screen"
    const val KVIZOVI_SCREEN = "kvizovi_screen"
}

@Composable
fun NavGraph(
    navController: NavHostController = rememberNavController(),
    viewModel: KvizViewModel = viewModel()
) {
    NavHost(
        navController = navController,
        startDestination = Routes.FILTER_SCREEN
    ) {
        composable(Routes.FILTER_SCREEN) {
            FilterScreen(
                viewModel = viewModel,
                onNavigateToKvizovi = {
                    navController.navigate(Routes.KVIZOVI_SCREEN)
                }
            )
        }

        composable(Routes.KVIZOVI_SCREEN) {
            KvizoviScreen(
                viewModel = viewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}