package com.example.ui

import android.app.Application
import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import androidx.core.content.FileProvider
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.LogoDatabase
import com.example.data.LogoRepository
import com.example.data.SavedLogo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileOutputStream
import java.util.UUID

class LogoViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: LogoRepository
    val savedLogos: StateFlow<List<SavedLogo>>

    init {
        val database = LogoDatabase.getDatabase(application)
        repository = LogoRepository(database.logoDao())
        savedLogos = repository.allLogos.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    }

    // --- ACTIVE EDITING STATE ---
    private val _currentEditingLogo = MutableStateFlow(createDefaultLogo("NEXVORA"))
    val currentEditingLogo: StateFlow<SavedLogo> = _currentEditingLogo.asStateFlow()

    // --- JERSEY STATE ---
    private val _jerseyPlayerName = MutableStateFlow("PRO_GAMER")
    val jerseyPlayerName = _jerseyPlayerName.asStateFlow()

    private val _jerseyNumber = MutableStateFlow("07")
    val jerseyNumber = _jerseyNumber.asStateFlow()

    private val _jerseyColor = MutableStateFlow("#0E0816")
    val jerseyColor = _jerseyColor.asStateFlow()

    private val _jerseyAccentColor = MutableStateFlow("#00FFFF")
    val jerseyAccentColor = _jerseyAccentColor.asStateFlow()

    // --- TEAM NAME GENERATION STATE ---
    private val _generatedNames = MutableStateFlow<List<String>>(emptyList())
    val generatedNames = _generatedNames.asStateFlow()

    // --- HISTORY / UNDO-REDO STACK ---
    private val undoStack = mutableListOf<SavedLogo>()
    private val redoStack = mutableListOf<SavedLogo>()

    fun createDefaultLogo(name: String): SavedLogo {
        return SavedLogo(
            teamName = name,
            subtitle = "ESPORTS CLUB",
            mascotId = "wolf",
            fontName = "esports",
            textColorSolid = "#FFFFFF",
            textColorGradientStart = "#00FFFF",
            textColorGradientEnd = "#8A2BE2",
            useGradientText = true,
            strokeColor = "#000000",
            strokeWidth = 6f,
            glowColor = "#00FFFF",
            useGlow = true,
            mascotColorTint = "#FFFFFF",
            mascotSecondaryColor = "#8A2BE2",
            bgColor = "#0E0816",
            bgType = "gradient",
            bgGradientStart = "#0E0816",
            bgGradientEnd = "#1B0B33",
            stickerType = "none",
            shapeType = "shield",
            shapeColor = "#130A24",
            shapeBorderColor = "#00FFFF",
            effectsType = "none",
            textScale = 1.0f,
            textOffsetX = 0f,
            textOffsetY = 145f,
            mascotScale = 1.15f,
            mascotOffsetX = 0f,
            mascotOffsetY = -15f
        )
    }

    fun startNewLogo(name: String) {
        _currentEditingLogo.value = createDefaultLogo(name)
        undoStack.clear()
        redoStack.clear()
    }

    fun loadLogoForEditing(logo: SavedLogo) {
        _currentEditingLogo.value = logo
        undoStack.clear()
        redoStack.clear()
    }

    private fun saveToHistory() {
        undoStack.add(_currentEditingLogo.value)
        if (undoStack.size > 20) {
            undoStack.removeAt(0)
        }
        redoStack.clear()
    }

    fun undo() {
        if (undoStack.isNotEmpty()) {
            val prev = undoStack.removeAt(undoStack.size - 1)
            redoStack.add(_currentEditingLogo.value)
            _currentEditingLogo.value = prev
        }
    }

    fun redo() {
        if (redoStack.isNotEmpty()) {
            val next = redoStack.removeAt(redoStack.size - 1)
            undoStack.add(_currentEditingLogo.value)
            _currentEditingLogo.value = next
        }
    }

    fun updateLogo(update: (SavedLogo) -> SavedLogo) {
        saveToHistory()
        _currentEditingLogo.value = update(_currentEditingLogo.value)
    }

    // --- JERSEY CUSTOMIZATION ACTIONS ---
    fun updateJersey(name: String, number: String, color: String, accent: String) {
        _jerseyPlayerName.value = name
        _jerseyNumber.value = number
        _jerseyColor.value = color
        _jerseyAccentColor.value = accent
    }

    // --- DATABASE ACTIONS ---
    fun saveCurrentLogo(onComplete: (Int) -> Unit) {
        viewModelScope.launch {
            val logo = _currentEditingLogo.value.copy(lastModified = System.currentTimeMillis())
            val id = repository.insertLogo(logo)
            _currentEditingLogo.value = logo.copy(id = id.toInt())
            onComplete(id.toInt())
        }
    }

    fun deleteLogo(logoId: Int) {
        viewModelScope.launch {
            repository.deleteLogoById(logoId)
        }
    }

    // --- GENERATE TEAM NAMES ---
    fun generateTeamNames(baseText: String = "") {
        val prefixes = listOf("Viper", "Apex", "Shadow", "Toxic", "Cyber", "Mega", "Alpha", "Giga", "Nova", "Dark", "Rogue", "Ghost", "Void", "Iron", "Storm", "Phoenix", "Hyper", "Metal", "Zen", "Blaze", "Quantum")
        val suffixes = listOf("Gaming", "Esports", "Squad", "Clan", "Studio", "Force", "Syndicate", "Legion", "Rage", "Vortex", "Elite", "Alliance", "Knights", "Titans", "Hunters", "Warriors", "Demons", "Wolves")
        val formats = listOf(
            { p: String, s: String -> "乂 $p $s 乂" },
            { p: String, s: String -> "『 $p $s 』" },
            { p: String, s: String -> "◥ ${p}_${s} ◤" },
            { p: String, s: String -> "★ $p $s ★" },
            { p: String, s: String -> "⚡ ${p}_RAGE ⚡" },
            { p: String, s: String -> "〆 $p $s 〆" },
            { p: String, s: String -> "$p $s ᵀᴱᴬᴹ" },
            { p: String, s: String -> "☣️ $p $s ☣️" },
            { p: String, s: String -> "⚔️ $p $s ⚔️" },
            { p: String, s: String -> "𝓍 ${p}_${s} 𝓍" }
        )

        val results = mutableListOf<String>()
        val textInput = baseText.trim().ifBlank { prefixes.random() }

        for (format in formats) {
            val randomSuffix = suffixes.random()
            results.add(format(textInput, randomSuffix))
        }
        _generatedNames.value = results
    }

    // --- EXPORT & SHARE ENGINE ---
    fun exportLogo(context: Context, isTransparent: Boolean, onComplete: (Uri?) -> Unit) {
        viewModelScope.launch {
            try {
                val logo = _currentEditingLogo.value
                val bitmap = LogoEditorComponents.createLogoBitmap(context, logo, isTransparent)
                
                // Save to cache directory to easily share via FileProvider
                val cachePath = File(context.cacheDir, "exports")
                cachePath.mkdirs()
                
                val file = File(cachePath, "esports_logo_${logo.teamName.lowercase().replace(" ", "_")}_${UUID.randomUUID().toString().take(6)}.png")
                val stream = FileOutputStream(file)
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream)
                stream.close()

                val contentUri = FileProvider.getUriForFile(
                    context,
                    "${context.packageName}.fileprovider",
                    file
                )
                onComplete(contentUri)
            } catch (e: Exception) {
                e.printStackTrace()
                onComplete(null)
            }
        }
    }
}
