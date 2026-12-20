package com.thusith.machimate.navigation

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Auth : Screen("auth")
    data object Home : Screen("home")
    data object MyTools : Screen("my_tools")
    data object Bookings : Screen("bookings")
    data object Profile : Screen("profile")
    data object AddMachine : Screen("add_machine")
    data object MachineDetail : Screen("machine_detail/{machineId}") {
        fun createRoute(machineId: String) = "machine_detail/$machineId"
    }
}