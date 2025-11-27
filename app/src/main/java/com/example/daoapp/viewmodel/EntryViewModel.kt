package com.example.daoapp.viewmodel

class EntryViewModel(
    private val repositoriSiswa: RepositoriSiswa
) : ViewModel() {

    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa = UIStateSiswa(
            detailSiswa = detailSiswa,
            isEntryValid = validateInput(detailSiswa)
        )
    }
    private fun validateInput(detailSiswa: DetailSiswa = uiStateSiswa.detailSiswa): Boolean {
        return detailSiswa.nama.isNotBlank() &&
                detailSiswa.alamat.isNotBlank() &&
                detailSiswa.telpon.isNotBlank()
    }

    fun saveSiswa() {
        if (validateInput()) {
            viewModelScope.launch {
                repositoriSiswa.insertSiswa(uiStateSiswa.detailSiswa.toSiswa())
            }
        }
    }
}