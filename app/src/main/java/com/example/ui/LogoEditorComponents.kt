package com.example.ui

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.net.Uri
import android.graphics.Color as AndroidColor
import android.graphics.LinearGradient
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.Path
import android.graphics.Rect
import android.graphics.Shader
import android.graphics.Typeface
import androidx.compose.foundation.Canvas as ComposeCanvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas

object LogoEditorComponents {

    // --- STRUCTS & METADATA ---
    data class MascotOption(val id: String, val name: String, val description: String)
    data class FontOption(val id: String, val name: String, val typeface: Typeface)
    data class BackgroundTypeOption(val id: String, val name: String)
    data class StickerOption(val id: String, val name: String)
    data class ShapeOption(val id: String, val name: String)
    data class EffectOption(val id: String, val name: String)

    val MASCOTS = listOf(
        MascotOption("wolf", "Cyber Wolf", "Geometric predator mask"),
        MascotOption("skull", "Gaming Skull", "Menacing skeletal warrior"),
        MascotOption("samurai", "Samurai Shogun", "Kabuto helmet with golden horns"),
        MascotOption("ninja", "Stealth Ninja", "Assassin cowl with glowing visor"),
        MascotOption("dragon", "Inferno Dragon", "Mythic armored serpent head"),
        MascotOption("demon", "Oni Demon", "Japanese folklore horned titan"),
        MascotOption("lion", "Apex Lion", "Spiky majestic poly-mane king"),
        MascotOption("eagle", "Storm Eagle", "Sharp cybernetic raptor profile"),
        MascotOption("robot", "Neo Robot", "Mecha battle mask with visor"),
        MascotOption("soldier", "Spec Ops", "Military helmet & tactical gear")
    )

    val FONTS = listOf(
        FontOption("esports", "ESPORTS ULTRA", Typeface.create("sans-serif-black", Typeface.BOLD)),
        FontOption("tech", "TECH CYBER", Typeface.create("monospace", Typeface.BOLD)),
        FontOption("neon", "GLOW NEON", Typeface.create("sans-serif", Typeface.BOLD_ITALIC)),
        FontOption("gothic", "GOTHIC DOOM", Typeface.create("serif", Typeface.BOLD)),
        FontOption("modern", "MODERN SLICK", Typeface.create("sans-serif-condensed", Typeface.BOLD_ITALIC)),
        FontOption("brush", "BRUSH RAGE", Typeface.create("sans-serif", Typeface.BOLD))
    )

    val STICKERS = listOf(
        StickerOption("none", "None"),
        StickerOption("wings", "Guardian Wings"),
        StickerOption("crown", "Victory Crown"),
        StickerOption("lightning", "Storm Bolts"),
        StickerOption("stars", "Apex Stars"),
        StickerOption("swords", "Crossed Swords")
    )

    val SHAPES = listOf(
        ShapeOption("none", "None"),
        ShapeOption("shield", "Pro Shield"),
        ShapeOption("hexagon", "Cyber Hexagon"),
        ShapeOption("badge", "Esports Badge"),
        ShapeOption("circle", "Neon Ring")
    )

    val BACKGROUNDS = listOf(
        BackgroundTypeOption("solid", "Flat Dark"),
        BackgroundTypeOption("gradient", "Neon Ambient"),
        BackgroundTypeOption("smoke", "Abyssal Smoke"),
        BackgroundTypeOption("galaxy", "Cosmic Rift"),
        BackgroundTypeOption("cyber", "Cyber Grid")
    )

    // --- PROCEDURAL GEOMETRIC WOLF MASCOT ---
    private fun drawWolf(canvas: Canvas, paint: Paint, size: Float, color1: Int, color2: Int) {
        val cx = size / 2f
        val cy = size / 2f
        val scale = size / 512f

        val path = Path()

        // Background Shadow Base
        paint.color = AndroidColor.BLACK
        paint.style = Paint.Style.FILL_AND_STROKE
        paint.strokeWidth = 10f * scale
        
        path.reset()
        path.moveTo(cx, cy - 140f * scale)
        path.lineTo(cx + 120f * scale, cy - 40f * scale)
        path.lineTo(cx + 150f * scale, cy + 80f * scale)
        path.lineTo(cx + 80f * scale, cy + 180f * scale)
        path.lineTo(cx, cy + 220f * scale)
        path.lineTo(cx - 80f * scale, cy + 180f * scale)
        path.lineTo(cx - 150f * scale, cy + 80f * scale)
        path.lineTo(cx - 120f * scale, cy - 40f * scale)
        path.close()
        canvas.drawPath(path, paint)

        // Main Wolf Poly Shapes
        paint.style = Paint.Style.FILL
        
        // Forehead (Left)
        paint.color = color1
        path.reset()
        path.moveTo(cx, cy - 120f * scale)
        path.lineTo(cx - 50f * scale, cy - 30f * scale)
        path.lineTo(cx, cy - 10f * scale)
        path.close()
        canvas.drawPath(path, paint)

        // Forehead (Right)
        paint.color = color2
        path.reset()
        path.moveTo(cx, cy - 120f * scale)
        path.lineTo(cx + 50f * scale, cy - 30f * scale)
        path.lineTo(cx, cy - 10f * scale)
        path.close()
        canvas.drawPath(path, paint)

        // Ears (Left)
        paint.color = color1
        paint.setAlpha(210)
        path.reset()
        path.moveTo(cx - 50f * scale, cy - 120f * scale)
        path.lineTo(cx - 110f * scale, cy - 60f * scale)
        path.lineTo(cx - 50f * scale, cy - 30f * scale)
        path.close()
        canvas.drawPath(path, paint)

        // Ears (Right)
        paint.color = color2
        paint.setAlpha(210)
        path.reset()
        path.moveTo(cx + 50f * scale, cy - 120f * scale)
        path.lineTo(cx + 110f * scale, cy - 60f * scale)
        path.lineTo(cx + 50f * scale, cy - 30f * scale)
        path.close()
        canvas.drawPath(path, paint)

        // Cheeks Left
        paint.color = color1
        path.reset()
        path.moveTo(cx - 50f * scale, cy - 30f * scale)
        path.lineTo(cx - 130f * scale, cy + 30f * scale)
        path.lineTo(cx - 40f * scale, cy + 50f * scale)
        path.close()
        canvas.drawPath(path, paint)

        // Cheeks Right
        paint.color = color2
        path.reset()
        path.moveTo(cx + 50f * scale, cy - 30f * scale)
        path.lineTo(cx + 130f * scale, cy + 30f * scale)
        path.lineTo(cx + 40f * scale, cy + 50f * scale)
        path.close()
        canvas.drawPath(path, paint)

        // Snout Ridge
        paint.color = color1
        path.reset()
        path.moveTo(cx, cy - 10f * scale)
        path.lineTo(cx - 30f * scale, cy + 60f * scale)
        path.lineTo(cx, cy + 120f * scale)
        path.close()
        canvas.drawPath(path, paint)

        paint.color = color2
        path.reset()
        path.moveTo(cx, cy - 10f * scale)
        path.lineTo(cx + 30f * scale, cy + 60f * scale)
        path.lineTo(cx, cy + 120f * scale)
        path.close()
        canvas.drawPath(path, paint)

        // Jaw Left
        paint.color = color1
        paint.setAlpha(230)
        path.reset()
        path.moveTo(cx - 40f * scale, cy + 50f * scale)
        path.lineTo(cx - 70f * scale, cy + 140f * scale)
        path.lineTo(cx, cy + 170f * scale)
        path.lineTo(cx, cy + 120f * scale)
        path.close()
        canvas.drawPath(path, paint)

        // Jaw Right
        paint.color = color2
        paint.setAlpha(230)
        path.reset()
        path.moveTo(cx + 40f * scale, cy + 50f * scale)
        path.lineTo(cx + 70f * scale, cy + 140f * scale)
        path.lineTo(cx, cy + 170f * scale)
        path.lineTo(cx, cy + 120f * scale)
        path.close()
        canvas.drawPath(path, paint)

        // Glowing Neon Eyes (Left: Green/Cyan, Right: Red/Magenta)
        paint.style = Paint.Style.FILL
        paint.color = AndroidColor.CYAN
        path.reset()
        path.moveTo(cx - 15f * scale, cy + 15f * scale)
        path.lineTo(cx - 45f * scale, cy + 10f * scale)
        path.lineTo(cx - 25f * scale, cy + 25f * scale)
        path.close()
        canvas.drawPath(path, paint)

        paint.color = AndroidColor.parseColor("#FF007F") // Neon Magenta
        path.reset()
        path.moveTo(cx + 15f * scale, cy + 15f * scale)
        path.lineTo(cx + 45f * scale, cy + 10f * scale)
        path.lineTo(cx + 25f * scale, cy + 25f * scale)
        path.close()
        canvas.drawPath(path, paint)

        paint.alpha = 255
    }

    // --- PROCEDURAL MENACING SKULL MASCOT ---
    private fun drawSkull(canvas: Canvas, paint: Paint, size: Float, color1: Int, color2: Int) {
        val cx = size / 2f
        val cy = size / 2f
        val scale = size / 512f
        val path = Path()

        // Background shadow base
        paint.color = AndroidColor.BLACK
        paint.style = Paint.Style.FILL_AND_STROKE
        paint.strokeWidth = 12f * scale
        path.moveTo(cx - 120f * scale, cy - 140f * scale)
        path.lineTo(cx + 120f * scale, cy - 140f * scale)
        path.lineTo(cx + 150f * scale, cy - 20f * scale)
        path.lineTo(cx + 100f * scale, cy + 180f * scale)
        path.lineTo(cx, cy + 220f * scale)
        path.lineTo(cx - 100f * scale, cy + 180f * scale)
        path.lineTo(cx - 150f * scale, cy - 20f * scale)
        path.close()
        canvas.drawPath(path, paint)

        paint.style = Paint.Style.FILL

        // Cranium Left
        paint.color = color1
        path.reset()
        path.moveTo(cx, cy - 120f * scale)
        path.cubicTo(cx - 110f * scale, cy - 120f * scale, cx - 130f * scale, cy - 40f * scale, cx - 120f * scale, cy + 10f * scale)
        path.lineTo(cx - 60f * scale, cy + 20f * scale)
        path.lineTo(cx, cy - 10f * scale)
        path.close()
        canvas.drawPath(path, paint)

        // Cranium Right
        paint.color = color2
        path.reset()
        path.moveTo(cx, cy - 120f * scale)
        path.cubicTo(cx + 110f * scale, cy - 120f * scale, cx + 130f * scale, cy - 40f * scale, cx + 120f * scale, cy + 10f * scale)
        path.lineTo(cx + 60f * scale, cy + 20f * scale)
        path.lineTo(cx, cy - 10f * scale)
        path.close()
        canvas.drawPath(path, paint)

        // Jaw & Teeth
        paint.color = color1
        path.reset()
        path.moveTo(cx - 60f * scale, cy + 60f * scale)
        path.lineTo(cx - 50f * scale, cy + 150f * scale)
        path.lineTo(cx, cy + 170f * scale)
        path.lineTo(cx, cy + 60f * scale)
        path.close()
        canvas.drawPath(path, paint)

        paint.color = color2
        path.reset()
        path.moveTo(cx + 60f * scale, cy + 60f * scale)
        path.lineTo(cx + 50f * scale, cy + 150f * scale)
        path.lineTo(cx, cy + 170f * scale)
        path.lineTo(cx, cy + 60f * scale)
        path.close()
        canvas.drawPath(path, paint)

        // Eye Sockets (Left: Hollow cyan, Right: Hollow cyan/red)
        paint.color = AndroidColor.BLACK
        path.reset()
        path.moveTo(cx - 20f * scale, cy - 10f * scale)
        path.lineTo(cx - 85f * scale, cy - 20f * scale)
        path.lineTo(cx - 65f * scale, cy + 25f * scale)
        path.lineTo(cx - 30f * scale, cy + 15f * scale)
        path.close()
        canvas.drawPath(path, paint)

        path.reset()
        path.moveTo(cx + 20f * scale, cy - 10f * scale)
        path.lineTo(cx + 85f * scale, cy - 20f * scale)
        path.lineTo(cx + 65f * scale, cy + 25f * scale)
        path.lineTo(cx + 30f * scale, cy + 15f * scale)
        path.close()
        canvas.drawPath(path, paint)

        // Neon Glow inside Eyes
        paint.color = color1
        canvas.drawCircle(cx - 55f * scale, cy + 2f * scale, 12f * scale, paint)
        paint.color = color2
        canvas.drawCircle(cx + 55f * scale, cy + 2f * scale, 12f * scale, paint)

        // Nose Cavity
        paint.color = AndroidColor.BLACK
        path.reset()
        path.moveTo(cx, cy + 15f * scale)
        path.lineTo(cx - 15f * scale, cy + 45f * scale)
        path.lineTo(cx + 15f * scale, cy + 45f * scale)
        path.close()
        canvas.drawPath(path, paint)
    }

    // --- PROCEDURAL SAMURAI SHOGUN MASCOT ---
    private fun drawSamurai(canvas: Canvas, paint: Paint, size: Float, color1: Int, color2: Int) {
        val cx = size / 2f
        val cy = size / 2f
        val scale = size / 512f
        val path = Path()

        // Background shadow base
        paint.color = AndroidColor.BLACK
        paint.style = Paint.Style.FILL_AND_STROKE
        paint.strokeWidth = 10f * scale
        path.moveTo(cx - 150f * scale, cy - 100f * scale)
        path.lineTo(cx + 150f * scale, cy - 100f * scale)
        path.lineTo(cx + 130f * scale, cy + 180f * scale)
        path.lineTo(cx, cy + 220f * scale)
        path.lineTo(cx - 130f * scale, cy + 180f * scale)
        path.close()
        canvas.drawPath(path, paint)

        paint.style = Paint.Style.FILL

        // Samurai Face Mask (Mempo)
        paint.color = color1
        path.reset()
        path.moveTo(cx, cy + 30f * scale)
        path.lineTo(cx - 80f * scale, cy + 30f * scale)
        path.lineTo(cx - 70f * scale, cy + 130f * scale)
        path.lineTo(cx, cy + 170f * scale)
        path.close()
        canvas.drawPath(path, paint)

        paint.color = color2
        path.reset()
        path.moveTo(cx, cy + 30f * scale)
        path.lineTo(cx + 80f * scale, cy + 30f * scale)
        path.lineTo(cx + 70f * scale, cy + 130f * scale)
        path.lineTo(cx, cy + 170f * scale)
        path.close()
        canvas.drawPath(path, paint)

        // Kabuto Helmet Top
        paint.color = AndroidColor.parseColor("#1C1A27")
        path.reset()
        path.moveTo(cx, cy - 110f * scale)
        path.cubicTo(cx - 100f * scale, cy - 110f * scale, cx - 110f * scale, cy - 10f * scale, cx - 100f * scale, cy + 20f * scale)
        path.lineTo(cx + 100f * scale, cy + 20f * scale)
        path.cubicTo(cx + 110f * scale, cy - 10f * scale, cx + 100f * scale, cy - 110f * scale, cx, cy - 110f * scale)
        path.close()
        canvas.drawPath(path, paint)

        // Massive Samurai Golden Horns (V-crest)
        paint.color = AndroidColor.parseColor("#FFD700") // Gold
        path.reset()
        path.moveTo(cx, cy - 50f * scale)
        path.lineTo(cx - 120f * scale, cy - 140f * scale)
        path.lineTo(cx - 130f * scale, cy - 80f * scale)
        path.lineTo(cx, cy - 10f * scale)
        path.lineTo(cx + 130f * scale, cy - 80f * scale)
        path.lineTo(cx + 120f * scale, cy - 140f * scale)
        path.close()
        canvas.drawPath(path, paint)

        // Red center gem
        paint.color = AndroidColor.RED
        canvas.drawCircle(cx, cy - 35f * scale, 15f * scale, paint)

        // Glowing slit eyes
        paint.color = color2
        path.reset()
        path.moveTo(cx - 15f * scale, cy + 50f * scale)
        path.lineTo(cx - 60f * scale, cy + 45f * scale)
        path.lineTo(cx - 25f * scale, cy + 60f * scale)
        path.close()
        canvas.drawPath(path, paint)

        path.reset()
        path.moveTo(cx + 15f * scale, cy + 50f * scale)
        path.lineTo(cx + 60f * scale, cy + 45f * scale)
        path.lineTo(cx + 25f * scale, cy + 60f * scale)
        path.close()
        canvas.drawPath(path, paint)
    }

    // --- FALLBACK GENERIC DRAWING FOR OTHER MASCOTS ---
    // Instead of drawing thin icons, we build bold geometric templates based on mascot ID
    fun drawMascot(canvas: Canvas, paint: Paint, size: Float, mascotId: String, color1: Int, color2: Int) {
        when (mascotId) {
            "wolf" -> drawWolf(canvas, paint, size, color1, color2)
            "skull" -> drawSkull(canvas, paint, size, color1, color2)
            "samurai" -> drawSamurai(canvas, paint, size, color1, color2)
            else -> {
                // Procedural warrior mask for other categories (Ninja, Dragon, Demon, Lion, Eagle, Robot, Soldier)
                // Let's create an incredibly stylized cyber helmet!
                val cx = size / 2f
                val cy = size / 2f
                val scale = size / 512f
                val path = Path()

                // Shadow Base
                paint.color = AndroidColor.BLACK
                paint.style = Paint.Style.FILL_AND_STROKE
                paint.strokeWidth = 10f * scale
                path.moveTo(cx, cy - 130f * scale)
                path.lineTo(cx + 120f * scale, cy - 60f * scale)
                path.lineTo(cx + 110f * scale, cy + 120f * scale)
                path.lineTo(cx, cy + 200f * scale)
                path.lineTo(cx - 110f * scale, cy + 120f * scale)
                path.lineTo(cx - 120f * scale, cy - 60f * scale)
                path.close()
                canvas.drawPath(path, paint)

                paint.style = Paint.Style.FILL

                // Left Armor Plate
                paint.color = color1
                path.reset()
                path.moveTo(cx, cy - 110f * scale)
                path.lineTo(cx - 95f * scale, cy - 45f * scale)
                path.lineTo(cx - 85f * scale, cy + 100f * scale)
                path.lineTo(cx, cy + 175f * scale)
                path.close()
                canvas.drawPath(path, paint)

                // Right Armor Plate
                paint.color = color2
                path.reset()
                path.moveTo(cx, cy - 110f * scale)
                path.lineTo(cx + 95f * scale, cy - 45f * scale)
                path.lineTo(cx + 85f * scale, cy + 100f * scale)
                path.lineTo(cx, cy + 175f * scale)
                path.close()
                canvas.drawPath(path, paint)

                // Center visor
                paint.color = AndroidColor.parseColor("#12101F")
                path.reset()
                path.moveTo(cx, cy - 30f * scale)
                path.lineTo(cx - 70f * scale, cy - 10f * scale)
                path.lineTo(cx - 40f * scale, cy + 40f * scale)
                path.lineTo(cx, cy + 20f * scale)
                path.lineTo(cx + 40f * scale, cy + 40f * scale)
                path.lineTo(cx + 70f * scale, cy - 10f * scale)
                path.close()
                canvas.drawPath(path, paint)

                // Neon glowing eyes inside visor
                paint.color = color1
                canvas.drawCircle(cx - 30f * scale, cy + 5f * scale, 12f * scale, paint)
                paint.color = color2
                canvas.drawCircle(cx + 30f * scale, cy + 5f * scale, 12f * scale, paint)

                // Crest on top
                paint.color = AndroidColor.parseColor("#FF1493") // Deep pink
                path.reset()
                path.moveTo(cx, cy - 125f * scale)
                path.lineTo(cx - 30f * scale, cy - 80f * scale)
                path.lineTo(cx + 30f * scale, cy - 80f * scale)
                path.close()
                canvas.drawPath(path, paint)
            }
        }
    }

    // --- SHAPE & BACKGROUND BOUNDARIES ---
    fun drawShapeFrame(canvas: Canvas, paint: Paint, size: Float, shapeType: String, bgColorHex: String, borderColorHex: String) {
        val cx = size / 2f
        val cy = size / 2f
        val scale = size / 512f
        val path = Path()

        paint.style = Paint.Style.FILL_AND_STROKE
        paint.color = AndroidColor.parseColor(bgColorHex)
        paint.strokeWidth = 8f * scale

        when (shapeType) {
            "shield" -> {
                path.moveTo(cx, 40f * scale)
                path.cubicTo(cx + 170f * scale, 40f * scale, cx + 220f * scale, 100f * scale, cx + 210f * scale, 240f * scale)
                path.cubicTo(cx + 190f * scale, 370f * scale, cx + 110f * scale, 440f * scale, cx, 480f * scale)
                path.cubicTo(cx - 110f * scale, 440f * scale, cx - 190f * scale, 370f * scale, cx - 210f * scale, 240f * scale)
                path.cubicTo(cx - 220f * scale, 100f * scale, cx - 170f * scale, 40f * scale, cx, 40f * scale)
                path.close()
                canvas.drawPath(path, paint)

                // Neon Outline Glow
                paint.style = Paint.Style.STROKE
                paint.color = AndroidColor.parseColor(borderColorHex)
                paint.strokeWidth = 14f * scale
                canvas.drawPath(path, paint)
            }
            "hexagon" -> {
                path.moveTo(cx, 30f * scale)
                path.lineTo(cx + 200f * scale, 120f * scale)
                path.lineTo(cx + 200f * scale, 370f * scale)
                path.lineTo(cx, 460f * scale)
                path.lineTo(cx - 200f * scale, 370f * scale)
                path.lineTo(cx - 200f * scale, 120f * scale)
                path.close()
                canvas.drawPath(path, paint)

                paint.style = Paint.Style.STROKE
                paint.color = AndroidColor.parseColor(borderColorHex)
                paint.strokeWidth = 12f * scale
                canvas.drawPath(path, paint)
            }
            "badge" -> {
                path.moveTo(cx, 50f * scale)
                path.lineTo(cx + 210f * scale, 100f * scale)
                path.lineTo(cx + 170f * scale, 360f * scale)
                path.lineTo(cx, 470f * scale)
                path.lineTo(cx - 170f * scale, 360f * scale)
                path.lineTo(cx - 210f * scale, 100f * scale)
                path.close()
                canvas.drawPath(path, paint)

                paint.style = Paint.Style.STROKE
                paint.color = AndroidColor.parseColor(borderColorHex)
                paint.strokeWidth = 12f * scale
                canvas.drawPath(path, paint)
            }
            "circle" -> {
                canvas.drawCircle(cx, cy, 210f * scale, paint)
                paint.style = Paint.Style.STROKE
                paint.color = AndroidColor.parseColor(borderColorHex)
                paint.strokeWidth = 14f * scale
                canvas.drawCircle(cx, cy, 210f * scale, paint)
            }
            else -> {} // "none"
        }
    }

    // --- STICKERS (WINGS, CROWN, ETC.) ---
    fun drawSticker(canvas: Canvas, paint: Paint, size: Float, stickerType: String, tintColorHex: String) {
        val cx = size / 2f
        val cy = size / 2f
        val scale = size / 512f
        val path = Path()

        paint.style = Paint.Style.FILL
        paint.color = AndroidColor.parseColor(tintColorHex)

        when (stickerType) {
            "wings" -> {
                // Left Wing Feathers
                path.reset()
                path.moveTo(cx - 130f * scale, cy - 30f * scale)
                path.cubicTo(cx - 240f * scale, cy - 140f * scale, cx - 240f * scale, cy + 60f * scale, cx - 130f * scale, cy + 90f * scale)
                path.lineTo(cx - 120f * scale, cy + 40f * scale)
                path.close()
                canvas.drawPath(path, paint)

                // Right Wing Feathers
                path.reset()
                path.moveTo(cx + 130f * scale, cy - 30f * scale)
                path.cubicTo(cx + 240f * scale, cy - 140f * scale, cx + 240f * scale, cy + 60f * scale, cx + 130f * scale, cy + 90f * scale)
                path.lineTo(cx + 120f * scale, cy + 40f * scale)
                path.close()
                canvas.drawPath(path, paint)
            }
            "crown" -> {
                // Draw majestic crown on top
                path.reset()
                path.moveTo(cx - 60f * scale, cy - 140f * scale)
                path.lineTo(cx - 80f * scale, cy - 220f * scale)
                path.lineTo(cx - 30f * scale, cy - 180f * scale)
                path.lineTo(cx, cy - 250f * scale)
                path.lineTo(cx + 30f * scale, cy - 180f * scale)
                path.lineTo(cx + 80f * scale, cy - 220f * scale)
                path.lineTo(cx + 60f * scale, cy - 140f * scale)
                path.close()
                canvas.drawPath(path, paint)

                // Little circles on crown spikes
                canvas.drawCircle(cx, cy - 253f * scale, 6f * scale, paint)
                canvas.drawCircle(cx - 80f * scale, cy - 223f * scale, 5f * scale, paint)
                canvas.drawCircle(cx + 80f * scale, cy - 223f * scale, 5f * scale, paint)
            }
            "lightning" -> {
                // Left bolt
                path.reset()
                path.moveTo(cx - 160f * scale, cy - 120f * scale)
                path.lineTo(cx - 220f * scale, cy)
                path.lineTo(cx - 180f * scale, cy)
                path.lineTo(cx - 230f * scale, cy + 120f * scale)
                path.lineTo(cx - 150f * scale, cy + 10f * scale)
                path.lineTo(cx - 190f * scale, cy + 10f * scale)
                path.close()
                canvas.drawPath(path, paint)

                // Right bolt
                path.reset()
                path.moveTo(cx + 160f * scale, cy - 120f * scale)
                path.lineTo(cx + 220f * scale, cy)
                path.lineTo(cx + 180f * scale, cy)
                path.lineTo(cx + 230f * scale, cy + 120f * scale)
                path.lineTo(cx + 150f * scale, cy + 10f * scale)
                path.lineTo(cx + 190f * scale, cy + 10f * scale)
                path.close()
                canvas.drawPath(path, paint)
            }
            "stars" -> {
                // Top crescent stars
                drawStarShape(canvas, paint, cx, cy - 220f * scale, 15f * scale)
                drawStarShape(canvas, paint, cx - 50f * scale, cy - 205f * scale, 11f * scale)
                drawStarShape(canvas, paint, cx + 50f * scale, cy - 205f * scale, 11f * scale)
            }
            "swords" -> {
                // Cross swords in background
                paint.strokeWidth = 10f * scale
                paint.style = Paint.Style.STROKE
                
                // Sword 1
                canvas.drawLine(cx - 180f * scale, cy - 180f * scale, cx + 180f * scale, cy + 180f * scale, paint)
                // Sword 2
                canvas.drawLine(cx + 180f * scale, cy - 180f * scale, cx - 180f * scale, cy + 180f * scale, paint)
                
                paint.style = Paint.Style.FILL
            }
            else -> {}
        }
    }

    private fun drawStarShape(canvas: Canvas, paint: Paint, x: Float, y: Float, radius: Float) {
        val path = Path()
        val numPoints = 5
        var angle = -Math.PI / 2.0
        val angleIncrement = Math.PI / numPoints
        val innerRadius = radius * 0.4f

        for (i in 0 until numPoints * 2) {
            val r = if (i % 2 == 0) radius else innerRadius
            val px = (x + r * Math.cos(angle)).toFloat()
            val py = (y + r * Math.sin(angle)).toFloat()
            if (i == 0) {
                path.moveTo(px, py)
            } else {
                path.lineTo(px, py)
            }
            angle += angleIncrement
        }
        path.close()
        canvas.drawPath(path, paint)
    }

    private fun loadBitmapFromUri(context: Context?, uriStr: String?): Bitmap? {
        if (context == null || uriStr.isNullOrBlank()) return null
        return try {
            val uri = Uri.parse(uriStr)
            val inputStream = context.contentResolver.openInputStream(uri)
            val bitmap = android.graphics.BitmapFactory.decodeStream(inputStream)
            inputStream?.close()
            bitmap
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    // --- FULL REUSABLE LOGO COMPILER ---
    // Draws the entire composite Logo configuration onto an Android Canvas.
    // This allows exact visual replication on device and inside high-quality PNGs!
    fun compileLogoOnCanvas(
        logo: com.example.data.SavedLogo,
        canvas: Canvas,
        size: Float,
        context: Context? = null
    ) {
        val cx = size / 2f
        val cy = size / 2f
        val scale = size / 512f

        // 1. Draw Background texture / color
        val bgPaint = Paint().apply { isAntiAlias = true }
        when (logo.bgType) {
            "solid" -> {
                bgPaint.color = AndroidColor.parseColor(logo.bgColor)
                canvas.drawRect(0f, 0f, size, size, bgPaint)
            }
            "gradient" -> {
                val startColor = AndroidColor.parseColor(logo.bgGradientStart)
                val endColor = AndroidColor.parseColor(logo.bgGradientEnd)
                bgPaint.shader = LinearGradient(0f, 0f, size, size, startColor, endColor, Shader.TileMode.CLAMP)
                canvas.drawRect(0f, 0f, size, size, bgPaint)
            }
            "smoke", "galaxy" -> {
                // Dark stylized starry/space background with linear gradients
                val c1 = AndroidColor.parseColor("#0E0816")
                val c2 = AndroidColor.parseColor("#140424")
                val c3 = AndroidColor.parseColor(logo.glowColor)
                bgPaint.shader = LinearGradient(0f, size, size, 0f, c1, c2, Shader.TileMode.CLAMP)
                canvas.drawRect(0f, 0f, size, size, bgPaint)

                // Abstract nebula drawing using large translucent circles
                val circlesPaint = Paint().apply {
                    isAntiAlias = true
                    color = c3
                    alpha = 25
                    style = Paint.Style.FILL
                }
                canvas.drawCircle(cx - 100f * scale, cy + 100f * scale, 220f * scale, circlesPaint)
                circlesPaint.color = AndroidColor.parseColor(logo.textColorGradientEnd)
                circlesPaint.alpha = 15
                canvas.drawCircle(cx + 150f * scale, cy - 120f * scale, 300f * scale, circlesPaint)
            }
            "cyber" -> {
                // Cyber Grid
                bgPaint.color = AndroidColor.parseColor("#07030D")
                canvas.drawRect(0f, 0f, size, size, bgPaint)

                val gridPaint = Paint().apply {
                    isAntiAlias = true
                    color = AndroidColor.parseColor(logo.glowColor)
                    alpha = 30
                    strokeWidth = 1.5f * scale
                    style = Paint.Style.STROKE
                }
                val step = 32f * scale
                var i = 0f
                while (i < size) {
                    canvas.drawLine(i, 0f, i, size, gridPaint)
                    canvas.drawLine(0f, i, size, i, gridPaint)
                    i += step
                }
            }
        }

        // Draw Custom Background if present
        if (!logo.customBgUri.isNullOrBlank() && context != null) {
            loadBitmapFromUri(context, logo.customBgUri)?.let { bgBitmap ->
                val matrix = Matrix()
                val bWidth = bgBitmap.width.toFloat()
                val bHeight = bgBitmap.height.toFloat()
                
                val scaleX = size / bWidth * logo.customBgScale
                val scaleY = size / bHeight * logo.customBgScale
                
                matrix.postScale(scaleX, scaleY, bWidth / 2f, bHeight / 2f)
                matrix.postRotate(logo.customBgRotation, bWidth / 2f, bHeight / 2f)
                
                val dx = (size - bWidth * scaleX) / 2f + (logo.customBgOffsetX * scale)
                val dy = (size - bHeight * scaleY) / 2f + (logo.customBgOffsetY * scale)
                matrix.postTranslate(dx, dy)
                
                val alphaPaint = Paint().apply {
                    isAntiAlias = true
                    alpha = (logo.customBgAlpha * 255).toInt().coerceIn(0, 255)
                    if (logo.filterBrightness != 1.0f || logo.filterContrast != 1.0f) {
                        val cm = android.graphics.ColorMatrix()
                        val b = logo.filterBrightness
                        val c = logo.filterContrast
                        val brightnessOffset = (b - 1.0f) * 255f
                        cm.set(floatArrayOf(
                            c, 0f, 0f, 0f, brightnessOffset,
                            0f, c, 0f, 0f, brightnessOffset,
                            0f, 0f, c, 0f, brightnessOffset,
                            0f, 0f, 0f, 1f, 0f
                        ))
                        colorFilter = android.graphics.ColorMatrixColorFilter(cm)
                    }
                }
                canvas.drawBitmap(bgBitmap, matrix, alphaPaint)
            }
        }

        val paint = Paint().apply {
            isAntiAlias = true
            isFilterBitmap = true
        }

        // 2. Draw Sticker (Wings, etc.)
        if (logo.stickerType != "none") {
            drawSticker(canvas, paint, size, logo.stickerType, logo.textColorGradientEnd)
        }

        // 3. Draw Shape Frame (Shield, Circle, etc.)
        if (logo.shapeType != "none") {
            drawShapeFrame(canvas, paint, size, logo.shapeType, logo.shapeColor, logo.shapeBorderColor)
        }

        // 4. Draw Mascot (Wolf, Skull, Samurai or Custom Imported Gallery Mascot)
        val mColor1 = AndroidColor.parseColor(logo.mascotColorTint)
        val mColor2 = AndroidColor.parseColor(logo.mascotSecondaryColor)

        if (!logo.customMascotUri.isNullOrBlank() && context != null) {
            loadBitmapFromUri(context, logo.customMascotUri)?.let { mascotBitmap ->
                canvas.save()
                val bWidth = mascotBitmap.width.toFloat()
                val bHeight = mascotBitmap.height.toFloat()
                
                val scaleFactor = (size * 0.5f) / Math.max(bWidth, bHeight) * logo.mascotScale
                
                val matrix = Matrix()
                matrix.postScale(scaleFactor, scaleFactor, bWidth / 2f, bHeight / 2f)
                matrix.postRotate(logo.customMascotRotation, bWidth / 2f, bHeight / 2f)
                
                val dx = cx - (bWidth * scaleFactor) / 2f + (logo.mascotOffsetX * scale)
                val dy = cy - (bHeight * scaleFactor) / 2f + (logo.mascotOffsetY * scale)
                matrix.postTranslate(dx, dy)
                
                val alphaPaint = Paint().apply {
                    isAntiAlias = true
                    alpha = (logo.customMascotAlpha * 255).toInt().coerceIn(0, 255)
                    if (logo.filterBrightness != 1.0f || logo.filterContrast != 1.0f) {
                        val cm = android.graphics.ColorMatrix()
                        val b = logo.filterBrightness
                        val c = logo.filterContrast
                        val brightnessOffset = (b - 1.0f) * 255f
                        cm.set(floatArrayOf(
                            c, 0f, 0f, 0f, brightnessOffset,
                            0f, c, 0f, 0f, brightnessOffset,
                            0f, 0f, c, 0f, brightnessOffset,
                            0f, 0f, 0f, 1f, 0f
                        ))
                        colorFilter = android.graphics.ColorMatrixColorFilter(cm)
                    }
                }
                canvas.drawBitmap(mascotBitmap, matrix, alphaPaint)
                canvas.restore()
            }
        } else {
            canvas.save()
            // Apply Mascot Translation & Scaling
            canvas.translate(logo.mascotOffsetX * scale, logo.mascotOffsetY * scale)
            canvas.scale(logo.mascotScale, logo.mascotScale, cx, cy)
            drawMascot(canvas, paint, size, logo.mascotId, mColor1, mColor2)
            canvas.restore()
        }

        // 5. Draw Team Name & Subtitle
        canvas.save()
        // Apply Text Translation & Scaling
        canvas.translate(logo.textOffsetX * scale, logo.textOffsetY * scale)
        canvas.scale(logo.textScale, logo.textScale, cx, cy)

        val textPaint = Paint().apply {
            isAntiAlias = true
            textAlign = Paint.Align.CENTER
            val fontOpt = FONTS.find { it.id == logo.fontName } ?: FONTS[0]
            typeface = fontOpt.typeface
        }

        // --- SUBTITLE ---
        if (logo.subtitle.isNotBlank()) {
            val subPaint = Paint().apply {
                isAntiAlias = true
                textAlign = Paint.Align.CENTER
                color = AndroidColor.WHITE
                textSize = 14f * scale
                typeface = Typeface.create("sans-serif", Typeface.BOLD)
                letterSpacing = 0.2f
            }
            // Draw subtitle background capsule
            val subRect = Rect()
            val subText = logo.subtitle.uppercase()
            subPaint.getTextBounds(subText, 0, subText.length, subRect)
            
            val capsPaint = Paint().apply {
                isAntiAlias = true
                color = AndroidColor.parseColor("#0F091A")
                style = Paint.Style.FILL
            }
            val rx = 60f * scale
            val ry = 10f * scale
            canvas.drawRoundRect(
                cx - subRect.width()/2f - 18f * scale,
                cy + 130f * scale,
                cx + subRect.width()/2f + 18f * scale,
                cy + 155f * scale,
                8f * scale, 8f * scale, capsPaint
            )

            // Draw subtitle glowing border
            capsPaint.apply {
                style = Paint.Style.STROKE
                color = AndroidColor.parseColor(logo.glowColor)
                strokeWidth = 2f * scale
            }
            canvas.drawRoundRect(
                cx - subRect.width()/2f - 18f * scale,
                cy + 130f * scale,
                cx + subRect.width()/2f + 18f * scale,
                cy + 155f * scale,
                8f * scale, 8f * scale, capsPaint
            )

            canvas.drawText(subText, cx, cy + 148f * scale, subPaint)
        }

        // --- TEAM NAME BANNER RIBBON ---
        val bannerPath = Path()
        bannerPath.moveTo(cx - 180f * scale, cy + 90f * scale)
        bannerPath.lineTo(cx + 180f * scale, cy + 90f * scale)
        bannerPath.lineTo(cx + 150f * scale, cy + 40f * scale)
        bannerPath.lineTo(cx - 150f * scale, cy + 40f * scale)
        bannerPath.close()

        val bannerFillPaint = Paint().apply {
            isAntiAlias = true
            style = Paint.Style.FILL
            color = AndroidColor.parseColor("#1B1229")
        }
        val bannerStrokePaint = Paint().apply {
            isAntiAlias = true
            style = Paint.Style.STROKE
            color = AndroidColor.parseColor(logo.glowColor)
            strokeWidth = 3f * scale
        }
        canvas.drawPath(bannerPath, bannerFillPaint)
        canvas.drawPath(bannerPath, bannerStrokePaint)

        // --- TEAM NAME TEXT ---
        val textStr = logo.teamName.uppercase()
        textPaint.textSize = 38f * scale

        // 1. Double Shadow Layer for Thick Cyber Look
        if (logo.useGlow) {
            textPaint.setShadowLayer(14f * scale, 0f, 0f, AndroidColor.parseColor(logo.glowColor))
        }

        // 2. Stroke / Outline (Drawn first)
        textPaint.color = AndroidColor.parseColor(logo.strokeColor)
        textPaint.style = Paint.Style.STROKE
        textPaint.strokeWidth = logo.strokeWidth * scale
        textPaint.strokeJoin = Paint.Join.ROUND
        canvas.drawText(textStr, cx, cy + 76f * scale, textPaint)

        // 3. Fill (Drawn over stroke)
        textPaint.style = Paint.Style.FILL
        textPaint.clearShadowLayer()

        if (logo.useGradientText) {
            val gradStart = AndroidColor.parseColor(logo.textColorGradientStart)
            val gradEnd = AndroidColor.parseColor(logo.textColorGradientEnd)
            textPaint.shader = LinearGradient(
                cx - 100f * scale, cy + 50f * scale,
                cx + 100f * scale, cy + 85f * scale,
                gradStart, gradEnd, Shader.TileMode.CLAMP
            )
        } else {
            textPaint.color = AndroidColor.parseColor(logo.textColorSolid)
        }
        canvas.drawText(textStr, cx, cy + 76f * scale, textPaint)

        canvas.restore()
    }

    // --- BITMAP EXPORT ENGINE ---
    // Generates a fully compiled, super crisp high-resolution 1024x1024 Bitmap.
    // It works entirely offline!
    fun createLogoBitmap(context: Context?, logo: com.example.data.SavedLogo, isTransparent: Boolean): Bitmap {
        val size = 1024f
        val bitmap = Bitmap.createBitmap(1024, 1024, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)

        // If transparent, we don't draw any background. Otherwise we compile the logo on it.
        if (isTransparent) {
            // Overwrite background type to solid, but make it transparent color
            val transparentLogo = logo.copy(bgType = "solid", bgColor = "#00000000")
            compileLogoOnCanvas(transparentLogo, canvas, size, context)
        } else {
            compileLogoOnCanvas(logo, canvas, size, context)
        }

        return bitmap
    }
}

@Composable
fun LogoPreview(
    logo: com.example.data.SavedLogo,
    modifier: Modifier = Modifier
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    Box(modifier = modifier) {
        ComposeCanvas(modifier = Modifier.fillMaxSize()) {
            drawIntoCanvas { composeCanvas ->
                val canvas = composeCanvas.nativeCanvas
                val size = size.width // Standard square canvas sizing
                LogoEditorComponents.compileLogoOnCanvas(logo, canvas, size, context)
            }
        }
    }
}
