package com.example.daoapp.viewmodel.provider

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.daoapp.viewmodel.EntryViewModel
import com.example.daoapp.viewmodel.HomeViewModel
import com.example.daoapp.repositori.AplikasiSiswa

object PenyediaViewModel {

    val Factory = viewModelFactory {
        initializer {
            val aplikasi = aplikasiSiswa()
            HomeViewModel(aplikasi.container.repositoriSiswa)
        }
        initializer {
            val aplikasi = aplikasiSiswa()
            EntryViewModel(aplikasi.container.repositoriSiswa)
        }
    }
}

fun CreationExtras.aplikasiSiswa(): AplikasiSiswa =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AplikasiSiswa)