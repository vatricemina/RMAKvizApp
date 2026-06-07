package ba.etf.rma26.projekat.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import ba.etf.rma26.projekat.ui.screen.FilterScreen
import ba.etf.rma26.projekat.ui.screen.KvizoviScreen
import ba.etf.rma26.projekat.ui.screen.KvizDetaljiScreen
import ba.etf.rma26.projekat.viewmodel.KvizViewModel

object Routes {
    const val FILTER_SCREEN = "filter_screen"
    const val KVIZOVI_SCREEN = "kvizovi_screen"
    const val KVIZ_DETALJI_SCREEN = "kviz_detalji_screen/{idKviza}"
    fun kvizDetalji(idKviza: Int) = "kviz_detalji_screen/$idKviza"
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
                onBack = { navController.popBackStack() },
                onKvizClick = { idKviza ->
                    navController.navigate(Routes.kvizDetalji(idKviza))
                }
            )
        }

        composable(
            route = Routes.KVIZ_DETALJI_SCREEN,
            arguments = listOf(navArgument("idKviza") { type = NavType.IntType })
        ) { backStackEntry ->
            val idKviza = backStackEntry.arguments?.getInt("idKviza") ?: return@composable
            KvizDetaljiScreen(
                idKviza = idKviza,
                onBack = { navController.popBackStack() }
            )
        }
    }
}