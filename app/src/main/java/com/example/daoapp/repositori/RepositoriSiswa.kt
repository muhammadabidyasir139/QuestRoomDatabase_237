package com.example.daoapp.repositori

import com.example.daoapp.room.Siswa
import com.example.daoapp.room.SiswaDao

interface RepositoriSiswa {
    fun getAllSiswaStream(): flow<List<Siswa>>
    suspend fun insertSiswa(siswa: Siswa)
}

class OfflineRepositoriSiswa(
    private val siswaDao: SiswaDao
): RepositoriSiswa{
    override fun getAllSiswaStream(): flow<List<Siswa>> = siswaDao.getAllSiswa()
    override suspend fun insertSiswa(siswa: Siswa) = siswaDao.insert(siswa)
}