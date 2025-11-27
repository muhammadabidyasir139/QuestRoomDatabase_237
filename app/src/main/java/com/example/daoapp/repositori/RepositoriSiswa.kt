package com.example.daoapp.repositori

import com.example.daoapp.room.Siswa
import com.example.daoapp.room.SiswaDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

interface RepositoriSiswa {
    fun getAllSiswaStream(): Flow<List<Siswa>>
    suspend fun insertSiswa(siswa: Siswa)
}

class OfflineRepositoriSiswa(
    private val siswaDao: SiswaDao
): RepositoriSiswa{
    override fun getAllSiswaStream(): Flow<List<Siswa>> = flowOf(siswaDao.getAllSiswa())
    override suspend fun insertSiswa(siswa: Siswa) = siswaDao.insert(siswa)
}