package com.example.ternakku.uicontroller.route

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ternakku.repositori.AplikasiTernak
import com.example.ternakku.uicontroller.view.HalamanDetail
import com.example.ternakku.uicontroller.view.HalamanEdit
import com.example.ternakku.uicontroller.view.HalamanEntry
import com.example.ternakku.uicontroller.view.HalamanHome
import com.example.ternakku.uicontroller.view.HalamanLogin

@Composable
fun TernakkuApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    val konteks = LocalContext.current
    val aplikasi = konteks.applicationContext as AplikasiTernak
    val mulaiDari = if (aplikasi.container.repositoryAuth.punyaSesi()) {
        DestinasiHome.route
    } else {
        DestinasiLogin.route
    }

    HostNavigasi(navController = navController, mulaiDari = mulaiDari, modifier = modifier)
}

@Composable
fun HostNavigasi(
    navController: NavHostController,
    mulaiDari: String,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = mulaiDari,
        modifier = modifier
    ) {
        composable(DestinasiLogin.route) {
            HalamanLogin(
                onBerhasil = {
                    navController.navigate(DestinasiHome.route) {
                        popUpTo(DestinasiLogin.route) { inclusive = true }
                    }
                }
            )
        }
        composable(DestinasiHome.route) {
            HalamanHome(
                navigateToEntry = { navController.navigate(DestinasiEntry.route) },
                onTernakClick = { idTernak ->
                    navController.navigate("${DestinasiDetail.route}/$idTernak")
                },
                navigasiKeLogin = {
                    navController.navigate(DestinasiLogin.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
        composable(DestinasiEntry.route) {
            HalamanEntry(navigateBack = { navController.navigateUp() })
        }
        composable(
            route = DestinasiDetail.routeWithArgs,
            arguments = listOf(navArgument(DestinasiDetail.idTernakArg) { type = NavType.IntType })
        ) {
            HalamanDetail(
                navigateToEdit = { idTernak ->
                    navController.navigate("${DestinasiEdit.route}/$idTernak")
                },
                navigateBack = { navController.navigateUp() }
            )
        }
        composable(
            route = DestinasiEdit.routeWithArgs,
            arguments = listOf(navArgument(DestinasiEdit.idTernakArg) { type = NavType.IntType })
        ) {
            HalamanEdit(navigateBack = { navController.navigateUp() })
        }
    }
}
