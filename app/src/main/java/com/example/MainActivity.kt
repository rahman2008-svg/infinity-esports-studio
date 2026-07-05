package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.AboutScreen
import com.example.ui.BrandingStudioScreen
import com.example.ui.HomeScreen
import com.example.ui.JerseyDesignerScreen
import com.example.ui.LogoEditorScreen
import com.example.ui.LogoViewModel
import com.example.ui.NameGeneratorScreen
import com.example.ui.NameInputScreen
import com.example.ui.SplashScreen
import com.example.ui.TemplateSelectionScreen
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MainNavigation()
            }
        }
    }
}

@Composable
fun MainNavigation() {
    val navController = rememberNavController()
    val logoViewModel: LogoViewModel = viewModel()

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "splash",
            modifier = Modifier.padding(innerPadding)
        ) {
            // 1. SPLASH SCREEN
            composable("splash") {
                SplashScreen(onTimeout = {
                    navController.navigate("home") {
                        popUpTo("splash") { inclusive = true }
                    }
                })
            }

            // 2. HOME SCREEN
            composable("home") {
                HomeScreen(
                    viewModel = logoViewModel,
                    onCreateNew = {
                        navController.navigate("name_input")
                    },
                    onEditExisting = { logo ->
                        logoViewModel.loadLogoForEditing(logo)
                        navController.navigate("editor")
                    },
                    onNavigateToStudio = {
                        navController.navigate("branding")
                    },
                    onNavigateToJersey = {
                        navController.navigate("jersey")
                    },
                    onNavigateToNameGen = {
                        navController.navigate("name_generator")
                    },
                    onNavigateToAbout = {
                        navController.navigate("about")
                    }
                )
            }

            // 3. NAME INPUT SCREEN
            composable("name_input") {
                NameInputScreen(
                    onContinue = { teamName ->
                        navController.navigate("template_selection/$teamName")
                    },
                    onBack = {
                        navController.popBackStack()
                    },
                    viewModel = logoViewModel
                )
            }

            // 4. TEMPLATE SELECTION
            composable(
                route = "template_selection/{teamName}",
                arguments = listOf(navArgument("teamName") { type = NavType.StringType })
            ) { backStackEntry ->
                val teamName = backStackEntry.arguments?.getString("teamName") ?: "NEXVORA"
                TemplateSelectionScreen(
                    teamName = teamName,
                    onTemplateChosen = { selectedLogo ->
                        logoViewModel.loadLogoForEditing(selectedLogo)
                        navController.navigate("editor")
                    },
                    onBack = {
                        navController.popBackStack()
                    },
                    viewModel = logoViewModel
                )
            }

            // 5. LOGO EDITOR SCREEN
            composable("editor") {
                LogoEditorScreen(
                    viewModel = logoViewModel,
                    onBack = {
                        navController.navigate("home") {
                            popUpTo("home") { inclusive = false }
                        }
                    },
                    onNavigateToBranding = {
                        navController.navigate("branding")
                    }
                )
            }

            // 6. BRANDING STUDIO / KIT
            composable("branding") {
                BrandingStudioScreen(
                    viewModel = logoViewModel,
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }

            // 7. JERSEY DESIGNER
            composable("jersey") {
                JerseyDesignerScreen(
                    viewModel = logoViewModel,
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }

            // 8. TEAM NAME GENERATOR
            composable("name_generator") {
                NameGeneratorScreen(
                    viewModel = logoViewModel,
                    onBack = {
                        navController.popBackStack()
                    },
                    onUseGeneratedName = { name ->
                        logoViewModel.startNewLogo(name)
                        navController.navigate("editor")
                    }
                )
            }

            // 9. ABOUT SCREEN
            composable("about") {
                AboutScreen(
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}
