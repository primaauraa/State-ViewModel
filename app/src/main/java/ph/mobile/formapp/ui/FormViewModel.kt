package ph.mobile.formapp.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class FormViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(FormUiState())
    val uiState: StateFlow<FormUiState> = _uiState.asStateFlow()

    fun onFirstNameChange(value: String) {
        _uiState.update { it.copy(firstName = value, errorFirstName = null) }
    }

    fun onLastNameChange(value: String) {
        _uiState.update { it.copy(lastName = value, errorLastName = null) }
    }

    fun onEmailChange(value: String) {
        _uiState.update { it.copy(email = value, errorEmail = null) }
    }

    fun submitData() {
        val state = _uiState.value
        var hasError = false

        var firstError: String? = null
        var lastError: String? = null
        var emailError: String? = null

        if (state.firstName.isBlank()) {
            firstError = "Nama depan wajib diisi"
            hasError = true
        }
        if (state.lastName.isBlank()) {
            lastError = "Nama belakang wajib diisi"
            hasError = true
        }
        if (!state.email.contains("@gmail.com")) {
            emailError = "Email tidak valid"
            hasError = true
        }

        if (hasError) {
            _uiState.update {
                it.copy(
                    errorFirstName = firstError,
                    errorLastName = lastError,
                    errorEmail = emailError,
                    successMessage = null
                )
            }
        } else {

            val fullName = "${state.firstName} ${state.lastName}"
            val email = state.email
            _uiState.update {
                it.copy(
                    fullName = fullName,
                    successMessage = "Data berhasil disimpan sebagai $fullName\nEmail: $email"
                )
            }
        }
    }

    fun resetForm() {
        _uiState.value = FormUiState()
    }
}
