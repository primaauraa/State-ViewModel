package ph.mobile.formapp.ui

data class FormUiState(
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val fullName: String = "",
    val errorFirstName: String? = null,
    val errorLastName: String? = null,
    val errorEmail: String? = null,
    val successMessage: String? = null
)
