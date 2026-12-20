package com.thusith.machimate.ui.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface SplashDestination {
    data object Loading : SplashDestination
    data object NavigateToHome : SplashDestination
    data object NavigateToAuth : SplashDestination
}

class SplashViewModel(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
) : ViewModel() {

    private val _destination = MutableStateFlow<SplashDestination>(SplashDestination.Loading)
    val destination: StateFlow<SplashDestination> = _destination.asStateFlow()

    init {
        checkAuthSession()
    }

    private fun checkAuthSession() {
        viewModelScope.launch {
            delay(2000L) // Allow smooth splash progress animation
            if (auth.currentUser != null) {
                _destination.value = SplashDestination.NavigateToHome
            } else {
                _destination.value = SplashDestination.NavigateToAuth
            }
        }
    }
}