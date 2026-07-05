package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "saved_logos")
data class SavedLogo(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val teamName: String,
    val subtitle: String = "",
    val mascotId: String, // e.g. "wolf", "dragon", "samurai", etc.
    val fontName: String, // e.g. "esports", "neon", "horror", "tech", "modern"
    val textColorSolid: String = "#FFFFFF",
    val textColorGradientStart: String = "#00FFFF",
    val textColorGradientEnd: String = "#8A2BE2",
    val useGradientText: Boolean = true,
    val strokeColor: String = "#000000",
    val strokeWidth: Float = 6f,
    val glowColor: String = "#00FFFF",
    val useGlow: Boolean = true,
    val mascotColorTint: String = "#FFFFFF",
    val mascotSecondaryColor: String = "#8A2BE2",
    val bgColor: String = "#0E0816",
    val bgType: String = "gradient", // "solid", "gradient", "smoke", "galaxy", "neon"
    val bgGradientStart: String = "#0E0816",
    val bgGradientEnd: String = "#1B0B33",
    val stickerType: String = "none", // "none", "wings", "crown", "lightning", "stars"
    val shapeType: String = "shield", // "none", "shield", "hexagon", "badge", "circle"
    val shapeColor: String = "#1A1423",
    val shapeBorderColor: String = "#00FFFF",
    val effectsType: String = "none", // "none", "smoke", "sparkles", "fire"
    val textScale: Float = 1.0f,
    val textOffsetX: Float = 0f,
    val textOffsetY: Float = 180f,
    val mascotScale: Float = 1.0f,
    val mascotOffsetX: Float = 0f,
    val mascotOffsetY: Float = -20f,
    val customMascotUri: String? = null,
    val customBgUri: String? = null,
    val customMascotRotation: Float = 0f,
    val customMascotAlpha: Float = 1.0f,
    val customBgAlpha: Float = 1.0f,
    val customBgScale: Float = 1.0f,
    val customBgOffsetX: Float = 0f,
    val customBgOffsetY: Float = 0f,
    val customBgRotation: Float = 0f,
    val filterBrightness: Float = 1.0f,
    val filterContrast: Float = 1.0f,
    val lastModified: Long = System.currentTimeMillis()
)
