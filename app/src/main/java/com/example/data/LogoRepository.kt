package com.example.data

import kotlinx.coroutines.flow.Flow

class LogoRepository(private val logoDao: LogoDao) {
    val allLogos: Flow<List<SavedLogo>> = logoDao.getAllLogos()

    suspend fun getLogoById(id: Int): SavedLogo? {
        return logoDao.getLogoById(id)
    }

    suspend fun insertLogo(logo: SavedLogo): Long {
        return logoDao.insertLogo(logo)
    }

    suspend fun deleteLogoById(id: Int) {
        logoDao.deleteLogoById(id)
    }
}
