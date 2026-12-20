package com.thusith.machimate.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thusith.machimate.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AuthUiState(
    val isRegisterMode: Boolean = true,
    val fullName: String = "",
    val phoneNumber: String = "",
    val district: String = "",
    val email: String = "",
    val password: String = "",
    val isPasswordVisible: Boolean = false,
    val userRole: String = "BOTH", // RENTER, OWNER, BOTH
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val isAuthSuccess: Boolean = false
)

class AuthViewModel(
    private val repository: AuthRepository = AuthRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun setMode(isRegister: Boolean) {
        _uiState.update { it.copy(isRegisterMode = isRegister, errorMessage = null) }
    }

    fun onFullNameChange(value: String) =
        _uiState.update { it.copy(fullName = value, errorMessage = null) }

    fun onPhoneChange(value: String) =
        _uiState.update { it.copy(phoneNumber = value, errorMessage = null) }

    fun onDistrictChange(value: String) =
        _uiState.update { it.copy(district = value, errorMessage = null) }

    fun onEmailChange(value: String) =
        _uiState.update { it.copy(email = value, errorMessage = null) }

    fun onPasswordChange(value: String) =
        _uiState.update { it.copy(password = value, errorMessage = null) }

    fun togglePasswordVisibility() =
        _uiState.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }

    fun onRoleChange(role: String) =
        _uiState.update { it.copy(userRole = role, errorMessage = null) }

    fun submit() {
        val state = _uiState.value

        if (state.email.isBlank() || state.password.length < 8) {
            _uiState.update {
                it.copy(errorMessage = "Enter a valid email and a password of at least 8 characters.")
            }
            return
        }

        if (state.isRegisterMode) {
            if (state.fullName.isBlank() || state.phoneNumber.isBlank() || state.district.isBlank()) {
                _uiState.update {
                    it.copy(errorMessage = "Please fill in your full name, phone number, and district.")
                }
                return
            }
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            val result = if (state.isRegisterMode) {
                repository.register(
                    fullName = state.fullName,
                    email = state.email,
                    password = state.password,
                    phoneNumber = state.phoneNumber,
                    town = state.district,
                    district = state.district,
                    workerType = state.userRole
                )
            } else {
                repository.login(email = state.email, password = state.password)
            }

            result.fold(
                onSuccess = {
                    _uiState.update { it.copy(isLoading = false, isAuthSuccess = true) }
                },
                onFailure = { error ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = error.localizedMessage ?: "Authentication failed."
                        )
                    }
                }
            )
        }
    }
}