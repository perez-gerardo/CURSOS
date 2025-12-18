package com.tecsup.cursos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.tecsup.cursos.ui.CursoViewModel
import com.tecsup.cursos.ui.screens.FormScreen
import com.tecsup.cursos.ui.screens.ListScreen
import com.tecsup.cursos.ui.theme.CURSOSTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CURSOSTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    val viewModel: CursoViewModel = viewModel(factory = CursoViewModel.Factory)

                    NavHost(navController = navController, startDestination = "list") {
                        composable("list") {
                            ListScreen(viewModel = viewModel, navController = navController)
                        }
                        composable(
                            "form/{cursoId}",
                            arguments = listOf(navArgument("cursoId") { type = NavType.IntType })
                        ) { backStackEntry ->
                            val cursoId = backStackEntry.arguments?.getInt("cursoId") ?: 0
                            FormScreen(
                                viewModel = viewModel,
                                navController = navController,
                                cursoId = cursoId
                            )
                        }
                    }
                }
            }
        }
    }
}