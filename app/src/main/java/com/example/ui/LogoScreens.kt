package com.example.ui

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import java.io.File
import java.io.FileOutputStream
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ColorLens
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.FormatPaint
import androidx.compose.material.icons.filled.FormatSize
import androidx.compose.material.icons.filled.GridOn
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Redo
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Undo
import androidx.compose.material.icons.filled.Wallpaper
import androidx.compose.material.icons.outlined.ArrowBackIos
import androidx.compose.material.icons.outlined.ArrowForwardIos
import androidx.compose.material.icons.outlined.Brush
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.OpenInNew
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material.icons.outlined.PostAdd
import androidx.compose.material.icons.outlined.RateReview
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.SavedLogo
import kotlinx.coroutines.delay

// COLOR PALETTE TOKENS
val CyberPurpleBg = Color(0xFF0A0A0C)
val CyberPinkAccent = Color(0xFF7000FF)
val CyberCyanAccent = Color(0xFF00F5FF)
val CyberDarkCard = Color(0xFF16161D)
val NeonYellowAccent = Color(0xFFFFD700)
val SophisticatedSecondaryCard = Color(0xFF1A1A24)

val SWATCH_COLORS = listOf(
    "#FFFFFF" to "White",
    "#00FFFF" to "Cyan",
    "#8A2BE2" to "Indigo",
    "#FF1493" to "Pink",
    "#FFD700" to "Gold",
    "#FF0000" to "Crimson",
    "#39FF14" to "Lime",
    "#000000" to "Black",
    "#130A24" to "Deep Violet"
)

// --- HELPER FOR GALLERLY IMAGE PERSISTENCE ---
fun copyUriToInternalStorage(context: Context, uri: Uri, prefix: String): String? {
    return try {
        val contentResolver = context.contentResolver
        val inputStream = contentResolver.openInputStream(uri) ?: return null
        val storageDir = File(context.filesDir, "imported")
        storageDir.mkdirs()
        val file = File(storageDir, "${prefix}_${System.currentTimeMillis()}.png")
        val outputStream = FileOutputStream(file)
        
        val buffer = ByteArray(4 * 1024)
        var read: Int
        while (inputStream.read(buffer).also { read = it } != -1) {
            outputStream.write(buffer, 0, read)
        }
        outputStream.flush()
        outputStream.close()
        inputStream.close()
        Uri.fromFile(file).toString()
    } catch (e: Exception) {
        e.printStackTrace()
        null
    }
}

// --- 1. SPLASH SCREEN ---
@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(2500)
        onTimeout()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CyberPurpleBg)
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_gaming_bg),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
            alpha = 0.35f
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(200.dp)
                    .clip(RoundedCornerShape(32.dp))
                    .border(3.dp, CyberCyanAccent, RoundedCornerShape(32.dp))
                    .background(CyberDarkCard)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_app_icon),
                    contentDescription = "Infinity Esports Logo",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "INFINITY ESPORTS",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                letterSpacing = 2.sp
            )
            
            Text(
                text = "STUDIO",
                fontSize = 24.sp,
                fontWeight = FontWeight.Light,
                color = CyberCyanAccent,
                letterSpacing = 6.sp
            )

            Spacer(modifier = Modifier.height(48.dp))

            LinearProgressIndicator(
                modifier = Modifier
                    .width(180.dp)
                    .clip(CircleShape),
                color = CyberPinkAccent,
                trackColor = Color.DarkGray
            )
        }
    }
}

// --- 2. HOME SCREEN ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: LogoViewModel,
    onCreateNew: () -> Unit,
    onEditExisting: (SavedLogo) -> Unit,
    onNavigateToStudio: () -> Unit,
    onNavigateToJersey: () -> Unit,
    onNavigateToNameGen: () -> Unit,
    onNavigateToAbout: () -> Unit
) {
    val context = LocalContext.current
    val savedLogos by viewModel.savedLogos.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Infinity brand mark with gradient background & glow styling
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    Brush.linearGradient(
                                        colors = listOf(CyberCyanAccent, CyberPinkAccent)
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "∞",
                                color = Color.White,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Black
                            )
                        }
                        Column {
                            Text(
                                "INFINITY",
                                color = Color.White,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.5.sp
                            )
                            Text(
                                "ESPORT STUDIO",
                                color = CyberCyanAccent,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Medium,
                                letterSpacing = 2.sp
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = CyberPurpleBg)
            )
        },
        containerColor = CyberPurpleBg
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.img_gaming_bg),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
                alpha = 0.15f
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // HERO FEATURE BANNER
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onCreateNew() }
                    ) {
                        // Ambient gradient glow behind the main hero card
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(160.dp)
                                .padding(horizontal = 8.dp, vertical = 6.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .background(
                                    Brush.linearGradient(
                                        colors = listOf(
                                            CyberCyanAccent.copy(alpha = 0.12f),
                                            CyberPinkAccent.copy(alpha = 0.12f)
                                        )
                                    )
                                )
                        )

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(160.dp),
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = CyberDarkCard),
                            border = borderStroke(1.dp, Color.White.copy(alpha = 0.08f))
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(20.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(4.dp))
                                            .background(CyberCyanAccent.copy(alpha = 0.12f))
                                            .padding(horizontal = 8.dp, vertical = 4.dp)
                                    ) {
                                        Text(
                                            "PRO BRANDING",
                                            fontSize = 9.sp,
                                            color = CyberCyanAccent,
                                            fontWeight = FontWeight.Bold,
                                            letterSpacing = 1.sp
                                        )
                                    }

                                    Spacer(modifier = Modifier.height(12.dp))

                                    Text(
                                        text = "CREATE NEW",
                                        fontSize = 24.sp,
                                        fontWeight = FontWeight.Black,
                                        color = Color.White,
                                        lineHeight = 24.sp
                                    )
                                    Text(
                                        text = "ESPORT LOGO",
                                        fontSize = 24.sp,
                                        fontWeight = FontWeight.Black,
                                        color = CyberCyanAccent,
                                        lineHeight = 24.sp
                                    )
                                }

                                Box(
                                    modifier = Modifier
                                        .size(72.dp)
                                        .clip(CircleShape)
                                        .background(Color.White.copy(alpha = 0.04f))
                                        .border(1.dp, Color.White.copy(alpha = 0.08f), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        Icons.Default.Add,
                                        contentDescription = "Create New Logo",
                                        tint = Color.White,
                                        modifier = Modifier.size(32.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // GRID UTILITY LAUNCHERS
                item {
                    Text(
                        "BRANDING SUITE",
                        fontSize = 11.sp,
                        color = Color(0xFF94A3B8), // slate-400
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.5.sp
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    Row(modifier = Modifier.fillMaxWidth()) {
                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .height(130.dp)
                                .clickable { onNavigateToStudio() },
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = CyberDarkCard),
                            border = borderStroke(0.5.dp, Color.White.copy(alpha = 0.06f))
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.SpaceBetween,
                                horizontalAlignment = Alignment.Start
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(40.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(CyberCyanAccent.copy(alpha = 0.15f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        Icons.Default.Wallpaper,
                                        contentDescription = null,
                                        tint = CyberCyanAccent,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                                Column {
                                    Text(
                                        "Branding Pack",
                                        color = Color.White,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        letterSpacing = 0.5.sp
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        "Covers & Wallpapers",
                                        color = Color(0xFF64748B), // slate-500
                                        fontSize = 10.sp
                                    )
                                }
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .height(130.dp)
                                .clickable { onNavigateToJersey() },
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = CyberDarkCard),
                            border = borderStroke(0.5.dp, Color.White.copy(alpha = 0.06f))
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.SpaceBetween,
                                horizontalAlignment = Alignment.Start
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(40.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(CyberPinkAccent.copy(alpha = 0.15f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        Icons.Default.Palette,
                                        contentDescription = null,
                                        tint = CyberPinkAccent,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                                Column {
                                    Text(
                                        "Team Jersey",
                                        color = Color.White,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        letterSpacing = 0.5.sp
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        "Mockup Generator",
                                        color = Color(0xFF64748B), // slate-500
                                        fontSize = 10.sp
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onNavigateToNameGen() },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = CyberDarkCard),
                        border = borderStroke(0.5.dp, Color.White.copy(alpha = 0.06f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(NeonYellowAccent.copy(alpha = 0.15f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    Icons.Default.AutoAwesome,
                                    contentDescription = null,
                                    tint = NeonYellowAccent,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    "Team Name Generator",
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp
                                )
                                Text(
                                    "Generate stylish Unicode gamer tags instantly",
                                    color = Color(0xFF64748B),
                                    fontSize = 11.sp
                                )
                            }
                            Icon(
                                Icons.Outlined.ArrowForwardIos,
                                contentDescription = null,
                                tint = Color(0xFF475569),
                                modifier = Modifier.size(14.dp)
                            )
                        }
                    }
                }

                // RECENT SAVED DESIGNS
                item {
                    Text(
                        "MY SAVED PROJECTS (${savedLogos.size})",
                        fontSize = 11.sp,
                        color = Color(0xFF94A3B8), // slate-400
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    if (savedLogos.isEmpty()) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(130.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = CyberDarkCard),
                            border = borderStroke(0.5.dp, Color.White.copy(alpha = 0.06f))
                        ) {
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text("No projects found", color = Color.LightGray, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text("Tap 'CREATE LOGO' above to start your first design", color = Color.Gray, fontSize = 12.sp)
                            }
                        }
                    } else {
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            contentPadding = PaddingValues(bottom = 8.dp)
                        ) {
                            items(savedLogos) { logo ->
                                Card(
                                    modifier = Modifier
                                        .width(135.dp)
                                        .clickable { onEditExisting(logo) },
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(containerColor = CyberDarkCard),
                                    border = borderStroke(0.5.dp, Color.White.copy(alpha = 0.06f))
                                ) {
                                    Column {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .aspectRatio(1f)
                                                .background(Color(0xFF07030C))
                                        ) {
                                            LogoPreview(logo = logo, modifier = Modifier.fillMaxSize())
                                        }
                                        Column(modifier = Modifier.padding(12.dp)) {
                                            Text(
                                                logo.teamName,
                                                color = Color.White,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 13.sp,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween,
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Text(
                                                    logo.mascotId.uppercase(),
                                                    color = CyberCyanAccent,
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.Bold
                                                )
                                                IconButton(
                                                    onClick = { viewModel.deleteLogo(logo.id) },
                                                    modifier = Modifier.size(24.dp)
                                                ) {
                                                    Icon(
                                                        Icons.Default.Delete,
                                                        contentDescription = "Delete",
                                                        tint = Color.Red,
                                                        modifier = Modifier.size(14.dp)
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // UTILITIES: RATE, PRIVACY, MORE
                item {
                    Text(
                        "MORE INFORMATION",
                        fontSize = 11.sp,
                        color = Color(0xFF94A3B8), // slate-400
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.5.sp
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(CyberDarkCard)
                            .border(borderStroke(0.5.dp, Color.White.copy(alpha = 0.06f)), RoundedCornerShape(16.dp))
                    ) {
                        UtilityRow(
                            icon = Icons.Outlined.RateReview,
                            title = "Rate Infinity Esports Studio",
                            subtitle = "Support us with 5 Stars on Google Play"
                        ) {
                            Toast.makeText(context, "Thank you for supporting us!", Toast.LENGTH_SHORT).show()
                        }
                        UtilityRow(
                            icon = Icons.Outlined.Security,
                            title = "Privacy Policy",
                            subtitle = "Read our terms & data usage practices"
                        ) {
                            Toast.makeText(context, "Redirecting to Privacy Policy...", Toast.LENGTH_SHORT).show()
                        }
                        UtilityRow(
                            icon = Icons.Outlined.Info,
                            title = "About Developer & Studio",
                            subtitle = "Prince AR Abdur Rahman & NexVora"
                        ) {
                            onNavigateToAbout()
                        }
                        UtilityRow(
                            icon = Icons.Outlined.Info,
                            title = "Version Info",
                            subtitle = "Build v1.0.0 (Pro Gaming Engine)"
                        ) {
                            Toast.makeText(context, "Designed & Powered by AI Studio", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun UtilityRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(Color(0x1AFFFFFF)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                icon,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(20.dp)
            )
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            Text(subtitle, color = Color.Gray, fontSize = 11.sp)
        }
        Icon(
            Icons.Outlined.ArrowForwardIos,
            contentDescription = null,
            tint = Color.DarkGray,
            modifier = Modifier.size(12.dp)
        )
    }
}

// --- 3. LOGO NAME INPUT SCREEN ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NameInputScreen(
    onContinue: (String) -> Unit,
    onBack: () -> Unit,
    viewModel: LogoViewModel
) {
    var teamName by remember { mutableStateOf("") }
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("TEAM NAME", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = CyberPurpleBg)
            )
        },
        containerColor = CyberPurpleBg
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.img_gaming_bg),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
                alpha = 0.15f
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    Icons.Default.Edit,
                    contentDescription = null,
                    tint = CyberCyanAccent,
                    modifier = Modifier.size(64.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    "ENTER YOUR ESPORTS NAME",
                    fontSize = 20.sp,
                    color = Color.White,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 1.sp
                )

                Text(
                    "This name will be compiled onto your ribbon graphics",
                    fontSize = 12.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(top = 4.dp),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(32.dp))

                OutlinedTextField(
                    value = teamName,
                    onValueChange = { if (it.length <= 16) teamName = it },
                    label = { Text("Team / Clan Name") },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedBorderColor = CyberCyanAccent,
                        unfocusedBorderColor = Color.DarkGray,
                        focusedLabelColor = CyberCyanAccent,
                        unfocusedLabelColor = Color.Gray
                    ),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text)
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Suggestion chips
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf("NexVora", "AR GAMING", "ShadowX").forEach { preset ->
                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .clickable { teamName = preset },
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = CyberDarkCard),
                            border = borderStroke(0.5.dp, Color.White.copy(alpha = 0.08f))
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(preset, color = CyberCyanAccent, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(48.dp))

                Button(
                    onClick = {
                        if (teamName.trim().isNotBlank()) {
                            onContinue(teamName.trim())
                        } else {
                            Toast.makeText(context, "Please enter a valid name first", Toast.LENGTH_SHORT).show()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = CyberPinkAccent)
                ) {
                    Text("CONTINUE TO TEMPLATES", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

// --- 4. TEMPLATE SELECTION ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TemplateSelectionScreen(
    teamName: String,
    onTemplateChosen: (SavedLogo) -> Unit,
    onBack: () -> Unit,
    viewModel: LogoViewModel
) {
    val categories = remember {
        listOf(
            "🔥 LAVA FIRE" to "#FF3D00",
            "⚡ NEON WAVE" to "#00FFFF",
            "👑 ROYAL GOLD" to "#FFD700",
            "🟢 TOXIC BIO" to "#39FF14",
            "🔮 DARK MAGIC" to "#8A2BE2",
            "💀 DEATH METAL" to "#666666",
            "❄️ ARCTIC FROST" to "#80D8FF",
            "🌌 GALAXY COSMOS" to "#E040FB",
            "🎖️ MILITARY CAMO" to "#4CAF50",
            "🌸 CHERRY BLOSSOM" to "#FF4081"
        )
    }
    
    var selectedCategoryIndex by remember { mutableStateOf(0) }
    
    // Generate 50 high-fidelity readymade design templates for the selected category in real-time
    val categoryTemplates = remember(selectedCategoryIndex, teamName) {
        val mascots = listOf("wolf", "skull", "samurai", "ninja", "dragon", "demon", "lion", "eagle", "robot", "soldier")
        val shapes = listOf("shield", "hexagon", "badge", "circle", "none")
        val stickers = listOf("wings", "crown", "lightning", "stars", "swords", "none")
        val bgs = listOf("solid", "gradient", "smoke", "galaxy", "cyber")
        val fonts = listOf("Teko", "Orbitron", "Permanent Marker", "Valorant", "Gamer")
        
        // Custom theme primary/secondary/accent colors tailored per theme
        val colors = when (selectedCategoryIndex) {
            0 -> listOf("#FF3D00", "#FF6D00", "#FFAB00", "#FF1744") // LAVA
            1 -> listOf("#00FFFF", "#00E5FF", "#18FFFF", "#00B0FF") // NEON
            2 -> listOf("#FFD700", "#FFC400", "#FFAB00", "#FFE082") // ROYAL
            3 -> listOf("#39FF14", "#00E676", "#B2FF59", "#76FF03") // TOXIC
            4 -> listOf("#8A2BE2", "#D500F9", "#AA00FF", "#E040FB") // MAGIC
            5 -> listOf("#666666", "#333333", "#212121", "#9E9E9E") // DEATH METAL
            6 -> listOf("#80D8FF", "#00B0FF", "#00E5FF", "#B2EBF2") // ARCTIC
            7 -> listOf("#E040FB", "#AA00FF", "#651FFF", "#D500F9") // GALAXY
            8 -> listOf("#4CAF50", "#2E7D32", "#1B5E20", "#81C784") // MILITARY
            9 -> listOf("#FF4081", "#F50057", "#FF80AB", "#E91E63") // CHERRY
            else -> listOf("#00FFFF", "#FF1493", "#FFD700", "#39FF14")
        }
        
        List(50) { i ->
            val mascot = mascots[i % mascots.size]
            val shape = shapes[(i + i/3) % shapes.size]
            val sticker = stickers[(i + i/2) % stickers.size]
            val bg = bgs[(i + i/5) % bgs.size]
            val font = fonts[(i + i/4) % fonts.size]
            
            val color1 = colors[i % colors.size]
            val color2 = colors[(i + 1) % colors.size]
            val color3 = colors[(i + 2) % colors.size]
            
            viewModel.createDefaultLogo(teamName).copy(
                mascotId = mascot,
                shapeType = shape,
                stickerType = sticker,
                bgType = bg,
                fontName = font,
                bgColor = "#0A0A0C",
                bgGradientStart = "#0B0410",
                bgGradientEnd = "#140424",
                mascotColorTint = color1,
                mascotSecondaryColor = color2,
                textColorSolid = color1,
                textColorGradientStart = color1,
                textColorGradientEnd = color2,
                strokeColor = color3,
                glowColor = color1,
                subtitle = "ESPORTS PRO"
            )
        }
    }

    Scaffold(
        topBar = {
            Column(modifier = Modifier.background(CyberPurpleBg)) {
                TopAppBar(
                    title = {
                        Column {
                            Text("CHOOSE TEMPLATE", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Text("500+ Readymade Designs Available", color = Color.Gray, fontSize = 11.sp)
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(
                                Icons.Default.ArrowBack,
                                contentDescription = "Back",
                                tint = Color.White
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = CyberPurpleBg)
                )
                
                // Category tabs list to switch categories
                ScrollableTabRow(
                    selectedTabIndex = selectedCategoryIndex,
                    containerColor = CyberPurpleBg,
                    edgePadding = 16.dp,
                    indicator = {},
                    divider = {}
                ) {
                    categories.forEachIndexed { index, (name, colorHex) ->
                        val isSelected = selectedCategoryIndex == index
                        val accentColor = Color(android.graphics.Color.parseColor(colorHex))
                        Tab(
                            selected = isSelected,
                            onClick = { selectedCategoryIndex = index },
                            modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(20.dp))
                                    .background(if (isSelected) accentColor else CyberDarkCard)
                                    .border(
                                        width = 1.dp,
                                        color = if (isSelected) Color.White.copy(alpha = 0.3f) else Color.White.copy(alpha = 0.08f),
                                        shape = RoundedCornerShape(20.dp)
                                    )
                                    .padding(horizontal = 16.dp, vertical = 8.dp)
                            ) {
                                Text(
                                    name,
                                    color = if (isSelected) Color.Black else Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp
                                )
                            }
                        }
                    }
                }
            }
        },
        containerColor = CyberPurpleBg
    ) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(categoryTemplates) { logo ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onTemplateChosen(logo) },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = CyberDarkCard),
                    border = androidx.compose.foundation.BorderStroke(0.5.dp, Color.White.copy(alpha = 0.08f))
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(1f)
                                .background(Color(0xFF07030C))
                        ) {
                            LogoPreview(logo = logo, modifier = Modifier.fillMaxSize())
                        }
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                "${logo.mascotId.uppercase()} - #${categoryTemplates.indexOf(logo) + 1}",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                categories[selectedCategoryIndex].first.substring(2),
                                color = Color.Gray,
                                fontSize = 10.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

// --- 5. LOGO EDITOR SCREEN (THE GRAND CENTERPIECE) ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LogoEditorScreen(
    viewModel: LogoViewModel,
    onBack: () -> Unit,
    onNavigateToBranding: () -> Unit
) {
    val logo by viewModel.currentEditingLogo.collectAsState()
    val context = LocalContext.current
    var activeTab by remember { mutableStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("PRO EDITOR", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.undo() }) {
                        Icon(
                            Icons.Default.Undo,
                            contentDescription = "Undo",
                            tint = Color.White
                        )
                    }
                    IconButton(onClick = { viewModel.redo() }) {
                        Icon(
                            Icons.Default.Redo,
                            contentDescription = "Redo",
                            tint = Color.White
                        )
                    }
                    IconButton(onClick = {
                        viewModel.saveCurrentLogo {
                            Toast.makeText(context, "Project Saved Locally!", Toast.LENGTH_SHORT).show()
                        }
                    }) {
                        Icon(
                            Icons.Default.Save,
                            contentDescription = "Save Project",
                            tint = CyberCyanAccent
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = CyberPurpleBg)
            )
        },
        containerColor = CyberPurpleBg
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // 1. LIVE HIGH RES PREVIEW
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1.1f)
                    .background(Color(0xFF07030D)),
                contentAlignment = Alignment.Center
            ) {
                LogoPreview(
                    logo = logo,
                    modifier = Modifier
                        .fillMaxWidth(0.9f)
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(16.dp))
                        .border(1.dp, Color.DarkGray, RoundedCornerShape(16.dp))
                )
            }

            // 2. EXPORT PANEL TRIGGER
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CyberDarkCard)
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = {
                        viewModel.exportLogo(context, isTransparent = false) { uri ->
                            if (uri != null) {
                                shareImageUri(context, uri)
                            } else {
                                Toast.makeText(context, "Export Failed", Toast.LENGTH_SHORT).show()
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = CyberPinkAccent),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        Icons.Default.Share,
                        contentDescription = null,
                        tint = Color.White
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("SHARE HD", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.width(10.dp))

                Button(
                    onClick = {
                        viewModel.exportLogo(context, isTransparent = true) { uri ->
                            if (uri != null) {
                                shareImageUri(context, uri)
                            } else {
                                Toast.makeText(context, "Export Failed", Toast.LENGTH_SHORT).show()
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = CyberCyanAccent),
                    modifier = Modifier.weight(1.1f)
                ) {
                    Icon(
                        Icons.Default.Share,
                        contentDescription = null,
                        tint = Color.Black
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("TRANSPARENT PNG", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                }

                Spacer(modifier = Modifier.width(10.dp))

                IconButton(
                    onClick = onNavigateToBranding,
                    modifier = Modifier
                        .background(Color(0x33FFFFFF), RoundedCornerShape(12.dp))
                        .size(40.dp)
                ) {
                    Icon(
                        Icons.Default.FormatPaint,
                        contentDescription = "Branding kit",
                        tint = Color.White
                    )
                }
            }

            // 3. EDIT TOOLBAR TABS
            val tabs = listOf("TEXT", "MASCOT", "FRAME", "STICKERS", "BG / EFFECT", "LAYERS")
            ScrollableTabRow(
                selectedTabIndex = activeTab,
                containerColor = CyberPurpleBg,
                contentColor = CyberCyanAccent,
                edgePadding = 12.dp
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = activeTab == index,
                        onClick = { activeTab = index },
                        text = { Text(title, fontWeight = FontWeight.Bold, fontSize = 13.sp) }
                    )
                }
            }

            // 4. EDITOR CONTROL PANEL (SCROLLABLE TAB BODY)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.9f)
                    .background(CyberPurpleBg)
            ) {
                when (activeTab) {
                    0 -> TextControlTab(logo, viewModel)
                    1 -> MascotControlTab(logo, viewModel)
                    2 -> FrameControlTab(logo, viewModel)
                    3 -> StickerControlTab(logo, viewModel)
                    4 -> BgControlTab(logo, viewModel)
                    5 -> LayerControlTab(logo, viewModel)
                }
            }
        }
    }
}

// --- SUB-CONTROLS FOR EDITOR ---

@Composable
fun TextControlTab(logo: SavedLogo, viewModel: LogoViewModel) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            OutlinedTextField(
                value = logo.teamName,
                onValueChange = { name -> viewModel.updateLogo { it.copy(teamName = name) } },
                label = { Text("Team Name") },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White, focusedBorderColor = CyberCyanAccent, unfocusedBorderColor = Color.DarkGray
                ),
                modifier = Modifier.fillMaxWidth()
            )
        }

        item {
            OutlinedTextField(
                value = logo.subtitle,
                onValueChange = { subtitle -> viewModel.updateLogo { it.copy(subtitle = subtitle) } },
                label = { Text("Subtitle / Motto") },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White, focusedBorderColor = CyberCyanAccent, unfocusedBorderColor = Color.DarkGray
                ),
                modifier = Modifier.fillMaxWidth()
            )
        }

        item {
            Text("SELECT GAMING FONT", color = Color.White, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(LogoEditorComponents.FONTS) { font ->
                    val isSelected = logo.fontName == font.id
                    Card(
                        modifier = Modifier
                            .width(130.dp)
                            .clickable { viewModel.updateLogo { it.copy(fontName = font.id) } },
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) CyberCyanAccent else CyberDarkCard
                        ),
                        border = borderStroke(1.dp, if (isSelected) CyberCyanAccent else Color.White.copy(alpha = 0.08f))
                    ) {
                        Box(modifier = Modifier.padding(12.dp), contentAlignment = Alignment.Center) {
                            Text(
                                font.name,
                                color = if (isSelected) Color.Black else Color.White,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }

        item {
            Text("TEXT COLOR TYPE", color = Color.White, fontWeight = FontWeight.Bold)
            Row(modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) {
                Button(
                    onClick = { viewModel.updateLogo { it.copy(useGradientText = false) } },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (!logo.useGradientText) CyberPinkAccent else CyberDarkCard
                    ),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("SOLID")
                }
                Spacer(modifier = Modifier.width(12.dp))
                Button(
                    onClick = { viewModel.updateLogo { it.copy(useGradientText = true) } },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (logo.useGradientText) CyberPinkAccent else CyberDarkCard
                    ),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("GRADIENT")
                }
            }
        }

        if (!logo.useGradientText) {
            item {
                Text("SOLID TEXT COLOR", color = Color.White, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                ColorPickerRow(selectedHex = logo.textColorSolid) { hex ->
                    viewModel.updateLogo { it.copy(textColorSolid = hex) }
                }
            }
        } else {
            item {
                Text("GRADIENT START", color = Color.White, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                ColorPickerRow(selectedHex = logo.textColorGradientStart) { hex ->
                    viewModel.updateLogo { it.copy(textColorGradientStart = hex) }
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text("GRADIENT END", color = Color.White, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                ColorPickerRow(selectedHex = logo.textColorGradientEnd) { hex ->
                    viewModel.updateLogo { it.copy(textColorGradientEnd = hex) }
                }
            }
        }

        item {
            Text("OUTLINE STROKE COLOR", color = Color.White, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            ColorPickerRow(selectedHex = logo.strokeColor) { hex ->
                viewModel.updateLogo { it.copy(strokeColor = hex) }
            }
        }

        item {
            Text("NEON GLOW COLOR", color = Color.White, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            ColorPickerRow(selectedHex = logo.glowColor) { hex ->
                viewModel.updateLogo { it.copy(glowColor = hex) }
            }
        }
    }
}

@Composable
fun MascotControlTab(logo: SavedLogo, viewModel: LogoViewModel) {
    val context = LocalContext.current
    val mascotPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            val savedPath = copyUriToInternalStorage(context, uri, "mascot")
            if (savedPath != null) {
                viewModel.updateLogo { it.copy(customMascotUri = savedPath) }
            }
        }
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = SophisticatedSecondaryCard),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.08f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "IMPORT GALLERY MASCOT",
                        color = CyberCyanAccent,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        "Load any custom photo/logo from your device to use as a mascot",
                        color = Color.Gray,
                        fontSize = 11.sp
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Button(
                            onClick = { mascotPickerLauncher.launch("image/*") },
                            colors = ButtonDefaults.buttonColors(containerColor = CyberCyanAccent),
                            modifier = Modifier.weight(1f).height(42.dp)
                        ) {
                            Text("Select Image", color = Color.Black, fontWeight = FontWeight.Bold)
                        }
                        
                        if (!logo.customMascotUri.isNullOrBlank()) {
                            Button(
                                onClick = { viewModel.updateLogo { it.copy(customMascotUri = null) } },
                                colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                                modifier = Modifier.weight(1f).height(42.dp)
                            ) {
                                Text("Remove", color = Color.White, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                    
                    if (!logo.customMascotUri.isNullOrBlank()) {
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("CUSTOM MASCOT ADJUSTMENTS", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        Text("Rotation (${logo.customMascotRotation.toInt()}°)", color = Color.Gray, fontSize = 11.sp)
                        Slider(
                            value = logo.customMascotRotation,
                            onValueChange = { rot -> viewModel.updateLogo { it.copy(customMascotRotation = rot) } },
                            valueRange = -180f..180f,
                            colors = SliderDefaults.colors(thumbColor = CyberCyanAccent, activeTrackColor = CyberCyanAccent)
                        )
                        
                        Spacer(modifier = Modifier.height(4.dp))
                        
                        Text("Opacity (${(logo.customMascotAlpha * 100).toInt()}%)", color = Color.Gray, fontSize = 11.sp)
                        Slider(
                            value = logo.customMascotAlpha,
                            onValueChange = { alp -> viewModel.updateLogo { it.copy(customMascotAlpha = alp) } },
                            valueRange = 0.0f..1.0f,
                            colors = SliderDefaults.colors(thumbColor = CyberCyanAccent, activeTrackColor = CyberCyanAccent)
                        )

                        Spacer(modifier = Modifier.height(4.dp))
                        
                        Text("Brightness (${"%.2f".format(logo.filterBrightness)})", color = Color.Gray, fontSize = 11.sp)
                        Slider(
                            value = logo.filterBrightness,
                            onValueChange = { b -> viewModel.updateLogo { it.copy(filterBrightness = b) } },
                            valueRange = 0.5f..2.0f,
                            colors = SliderDefaults.colors(thumbColor = CyberCyanAccent, activeTrackColor = CyberCyanAccent)
                        )

                        Spacer(modifier = Modifier.height(4.dp))
                        
                        Text("Contrast (${"%.2f".format(logo.filterContrast)})", color = Color.Gray, fontSize = 11.sp)
                        Slider(
                            value = logo.filterContrast,
                            onValueChange = { c -> viewModel.updateLogo { it.copy(filterContrast = c) } },
                            valueRange = 0.5f..2.0f,
                            colors = SliderDefaults.colors(thumbColor = CyberCyanAccent, activeTrackColor = CyberCyanAccent)
                        )
                    }
                }
            }
        }

        item {
            Text("CHOOSE VECTOR MASCOT", color = Color.White, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(10.dp))
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.height(220.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(LogoEditorComponents.MASCOTS) { mascot ->
                    val isSelected = logo.mascotId == mascot.id
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.updateLogo { it.copy(mascotId = mascot.id) } },
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) CyberCyanAccent else CyberDarkCard
                        ),
                        border = borderStroke(1.dp, if (isSelected) CyberCyanAccent else Color.White.copy(alpha = 0.08f))
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text(
                                mascot.name,
                                color = if (isSelected) Color.Black else Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                            Text(
                                mascot.description,
                                color = if (isSelected) Color.DarkGray else Color.Gray,
                                fontSize = 10.sp
                            )
                        }
                    }
                }
            }
        }

        item {
            Text("MASCOT MAIN SHIELD COLOR", color = Color.White, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            ColorPickerRow(selectedHex = logo.mascotColorTint) { hex ->
                viewModel.updateLogo { it.copy(mascotColorTint = hex) }
            }
        }

        item {
            Text("MASCOT SECONDARY ACCENT", color = Color.White, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            ColorPickerRow(selectedHex = logo.mascotSecondaryColor) { hex ->
                viewModel.updateLogo { it.copy(mascotSecondaryColor = hex) }
            }
        }
    }
}

@Composable
fun FrameControlTab(logo: SavedLogo, viewModel: LogoViewModel) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("SHIELD / SHAPE TYPE", color = Color.White, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(10.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(LogoEditorComponents.SHAPES) { shape ->
                    val isSelected = logo.shapeType == shape.id
                    Card(
                        modifier = Modifier
                            .width(130.dp)
                            .clickable { viewModel.updateLogo { it.copy(shapeType = shape.id) } },
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) CyberCyanAccent else CyberDarkCard
                        ),
                        border = borderStroke(1.dp, if (isSelected) CyberCyanAccent else Color.White.copy(alpha = 0.08f))
                    ) {
                        Box(modifier = Modifier.padding(12.dp), contentAlignment = Alignment.Center) {
                            Text(
                                shape.name,
                                color = if (isSelected) Color.Black else Color.White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        item {
            Text("FRAME BACKGROUND COLOR", color = Color.White, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            ColorPickerRow(selectedHex = logo.shapeColor) { hex ->
                viewModel.updateLogo { it.copy(shapeColor = hex) }
            }
        }

        item {
            Text("FRAME BORDER NEON HIGHLIGHT", color = Color.White, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            ColorPickerRow(selectedHex = logo.shapeBorderColor) { hex ->
                viewModel.updateLogo { it.copy(shapeBorderColor = hex) }
            }
        }
    }
}

@Composable
fun StickerControlTab(logo: SavedLogo, viewModel: LogoViewModel) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("DECORATIVE BRANDING ACCENTS", color = Color.White, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(10.dp))
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.height(180.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(LogoEditorComponents.STICKERS) { sticker ->
                    val isSelected = logo.stickerType == sticker.id
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.updateLogo { it.copy(stickerType = sticker.id) } },
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) CyberCyanAccent else CyberDarkCard
                        ),
                        border = borderStroke(1.dp, if (isSelected) CyberCyanAccent else Color.White.copy(alpha = 0.08f))
                    ) {
                        Box(modifier = Modifier.padding(14.dp), contentAlignment = Alignment.Center) {
                            Text(
                                sticker.name,
                                color = if (isSelected) Color.Black else Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BgControlTab(logo: SavedLogo, viewModel: LogoViewModel) {
    val context = LocalContext.current
    val bgPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            val savedPath = copyUriToInternalStorage(context, uri, "bg")
            if (savedPath != null) {
                viewModel.updateLogo { it.copy(customBgUri = savedPath) }
            }
        }
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = SophisticatedSecondaryCard),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.08f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "IMPORT CUSTOM BACKGROUND",
                        color = CyberCyanAccent,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        "Load any custom photo/texture from your device as a logo background",
                        color = Color.Gray,
                        fontSize = 11.sp
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Button(
                            onClick = { bgPickerLauncher.launch("image/*") },
                            colors = ButtonDefaults.buttonColors(containerColor = CyberCyanAccent),
                            modifier = Modifier.weight(1f).height(42.dp)
                        ) {
                            Text("Select Image", color = Color.Black, fontWeight = FontWeight.Bold)
                        }
                        
                        if (!logo.customBgUri.isNullOrBlank()) {
                            Button(
                                onClick = { viewModel.updateLogo { it.copy(customBgUri = null) } },
                                colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
                                modifier = Modifier.weight(1f).height(42.dp)
                            ) {
                                Text("Remove", color = Color.White, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                    
                    if (!logo.customBgUri.isNullOrBlank()) {
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("CUSTOM BACKGROUND ADJUSTMENTS", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        Text("Scale (${"%.2f".format(logo.customBgScale)})", color = Color.Gray, fontSize = 11.sp)
                        Slider(
                            value = logo.customBgScale,
                            onValueChange = { s -> viewModel.updateLogo { it.copy(customBgScale = s) } },
                            valueRange = 0.2f..3.0f,
                            colors = SliderDefaults.colors(thumbColor = CyberCyanAccent, activeTrackColor = CyberCyanAccent)
                        )
                        
                        Spacer(modifier = Modifier.height(4.dp))
                        
                        Text("Rotation (${logo.customBgRotation.toInt()}°)", color = Color.Gray, fontSize = 11.sp)
                        Slider(
                            value = logo.customBgRotation,
                            onValueChange = { rot -> viewModel.updateLogo { it.copy(customBgRotation = rot) } },
                            valueRange = -180f..180f,
                            colors = SliderDefaults.colors(thumbColor = CyberCyanAccent, activeTrackColor = CyberCyanAccent)
                        )
                        
                        Spacer(modifier = Modifier.height(4.dp))
                        
                        Text("Opacity (${(logo.customBgAlpha * 100).toInt()}%)", color = Color.Gray, fontSize = 11.sp)
                        Slider(
                            value = logo.customBgAlpha,
                            onValueChange = { alp -> viewModel.updateLogo { it.copy(customBgAlpha = alp) } },
                            valueRange = 0.0f..1.0f,
                            colors = SliderDefaults.colors(thumbColor = CyberCyanAccent, activeTrackColor = CyberCyanAccent)
                        )

                        Spacer(modifier = Modifier.height(4.dp))
                        
                        Text("X Offset (${logo.customBgOffsetX.toInt()}dp)", color = Color.Gray, fontSize = 11.sp)
                        Slider(
                            value = logo.customBgOffsetX,
                            onValueChange = { x -> viewModel.updateLogo { it.copy(customBgOffsetX = x) } },
                            valueRange = -300f..300f,
                            colors = SliderDefaults.colors(thumbColor = CyberCyanAccent, activeTrackColor = CyberCyanAccent)
                        )

                        Spacer(modifier = Modifier.height(4.dp))
                        
                        Text("Y Offset (${logo.customBgOffsetY.toInt()}dp)", color = Color.Gray, fontSize = 11.sp)
                        Slider(
                            value = logo.customBgOffsetY,
                            onValueChange = { y -> viewModel.updateLogo { it.copy(customBgOffsetY = y) } },
                            valueRange = -300f..300f,
                            colors = SliderDefaults.colors(thumbColor = CyberCyanAccent, activeTrackColor = CyberCyanAccent)
                        )
                    }
                }
            }
        }

        item {
            Text("BACKGROUND TYPE", color = Color.White, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(10.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(LogoEditorComponents.BACKGROUNDS) { bg ->
                    val isSelected = logo.bgType == bg.id
                    Card(
                        modifier = Modifier
                            .width(130.dp)
                            .clickable { viewModel.updateLogo { it.copy(bgType = bg.id) } },
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) CyberCyanAccent else CyberDarkCard
                        ),
                        border = borderStroke(1.dp, if (isSelected) CyberCyanAccent else Color.White.copy(alpha = 0.08f))
                    ) {
                        Box(modifier = Modifier.padding(12.dp), contentAlignment = Alignment.Center) {
                            Text(
                                bg.name,
                                color = if (isSelected) Color.Black else Color.White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        item {
            Text("SOLID / RADIAL BG FILL COLOR", color = Color.White, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            ColorPickerRow(selectedHex = logo.bgColor) { hex ->
                viewModel.updateLogo { it.copy(bgColor = hex, bgGradientStart = hex) }
            }
        }

        item {
            Text("GRADIENT END FILL COLOR", color = Color.White, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            ColorPickerRow(selectedHex = logo.bgGradientEnd) { hex ->
                viewModel.updateLogo { it.copy(bgGradientEnd = hex) }
            }
        }
    }
}

@Composable
fun LayerControlTab(logo: SavedLogo, viewModel: LogoViewModel) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("MASCOT TRANSFORM", color = Color.White, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))

            Text("Scale (${"%.2f".format(logo.mascotScale)})", color = Color.Gray, fontSize = 12.sp)
            Slider(
                value = logo.mascotScale,
                onValueChange = { s -> viewModel.updateLogo { it.copy(mascotScale = s) } },
                valueRange = 0.5f..2.0f,
                colors = SliderDefaults.colors(thumbColor = CyberCyanAccent, activeTrackColor = CyberCyanAccent)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text("Y Offset (${logo.mascotOffsetY.toInt()}dp)", color = Color.Gray, fontSize = 12.sp)
            Slider(
                value = logo.mascotOffsetY,
                onValueChange = { y -> viewModel.updateLogo { it.copy(mascotOffsetY = y) } },
                valueRange = -150f..150f,
                colors = SliderDefaults.colors(thumbColor = CyberCyanAccent, activeTrackColor = CyberCyanAccent)
            )
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
            Text("TEXT & BANNER TRANSFORM", color = Color.White, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))

            Text("Scale (${"%.2f".format(logo.textScale)})", color = Color.Gray, fontSize = 12.sp)
            Slider(
                value = logo.textScale,
                onValueChange = { s -> viewModel.updateLogo { it.copy(textScale = s) } },
                valueRange = 0.5f..2.0f,
                colors = SliderDefaults.colors(thumbColor = CyberPinkAccent, activeTrackColor = CyberPinkAccent)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text("Y Offset (${logo.textOffsetY.toInt()}dp)", color = Color.Gray, fontSize = 12.sp)
            Slider(
                value = logo.textOffsetY,
                onValueChange = { y -> viewModel.updateLogo { it.copy(textOffsetY = y) } },
                valueRange = -100f..250f,
                colors = SliderDefaults.colors(thumbColor = CyberPinkAccent, activeTrackColor = CyberPinkAccent)
            )
        }
    }
}

@Composable
fun ColorPickerRow(selectedHex: String, onColorSelected: (String) -> Unit) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        contentPadding = PaddingValues(vertical = 4.dp)
    ) {
        items(SWATCH_COLORS) { (hex, name) ->
            val isSelected = selectedHex.uppercase() == hex.uppercase()
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color(android.graphics.Color.parseColor(hex)))
                    .border(
                        2.dp,
                        if (isSelected) CyberCyanAccent else Color.Transparent,
                        CircleShape
                    )
                    .clickable { onColorSelected(hex) },
                contentAlignment = Alignment.Center
            ) {
                if (isSelected) {
                    Icon(
                        Icons.Default.Check,
                        contentDescription = "Selected",
                        tint = if (hex == "#FFFFFF") Color.Black else Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

// --- 6. TEAM BRANDING SUITE ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BrandingStudioScreen(
    viewModel: LogoViewModel,
    onBack: () -> Unit
) {
    val logo by viewModel.currentEditingLogo.collectAsState()
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("BRANDING STUDIO", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = CyberPurpleBg)
            )
        },
        containerColor = CyberPurpleBg
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = CyberDarkCard),
                    border = borderStroke(0.5.dp, Color.White.copy(alpha = 0.08f))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            "BRAND KIT COMPILER",
                            fontSize = 12.sp,
                            color = CyberCyanAccent,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Your custom logo is automatically rendered onto social templates, streaming overlays, and merchandise mockups below.",
                            fontSize = 13.sp,
                            color = Color.LightGray,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                }
            }

            // WALLPAPER MOCKUP
            item {
                BrandingMockupCard(
                    title = "SMARTPHONE WALLPAPER",
                    subtitle = "HD Mobile lock screen wallpaper",
                    aspectRatio = 9f/16f,
                    logo = logo,
                    viewModel = viewModel
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_gaming_bg),
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Brush.verticalGradient(listOf(Color.Transparent, Color(0xAA000000))))
                        )
                        // Logo in center
                        LogoPreview(
                            logo = logo.copy(bgType = "solid", bgColor = "#00000000"),
                            modifier = Modifier
                                .align(Alignment.Center)
                                .size(240.dp)
                        )
                        Text(
                            "INFINITY ESPORTS",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .padding(bottom = 32.dp),
                            letterSpacing = 4.sp
                        )
                    }
                }
            }

            // YOUTUBE BANNER MOCKUP
            item {
                BrandingMockupCard(
                    title = "YOUTUBE CHANNEL BANNER",
                    subtitle = "Header banner 16:9 template",
                    aspectRatio = 16f/9f,
                    logo = logo,
                    viewModel = viewModel
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color(0xFF0C0714))
                    ) {
                        // Cyber grid lines
                        val accentColor = Color(android.graphics.Color.parseColor(logo.glowColor))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(2.dp)
                                .align(Alignment.Center)
                                .background(accentColor)
                        )
                        Box(
                            modifier = Modifier
                                .size(120.dp)
                                .align(Alignment.Center)
                                .border(1.dp, accentColor, RoundedCornerShape(12.dp))
                                .background(Color(0xFF130A24))
                        ) {
                            LogoPreview(logo = logo, modifier = Modifier.fillMaxSize())
                        }
                    }
                }
            }

            // TWITCH OFFLINE SCREEN
            item {
                BrandingMockupCard(
                    title = "TWITCH OFFLINE BANNER",
                    subtitle = "Stream offline standby screen",
                    aspectRatio = 16f/9f,
                    logo = logo,
                    viewModel = viewModel
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_gaming_bg),
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize(),
                            alpha = 0.5f
                        )
                        Box(modifier = Modifier.fillMaxSize().background(Color(0x990E0816)))
                        
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            LogoPreview(
                                logo = logo.copy(bgType = "solid", bgColor = "#00000000"),
                                modifier = Modifier.size(100.dp)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("STREAM OFFLINE", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp, letterSpacing = 2.sp)
                            Text("We will be live soon!", color = Color.Gray, fontSize = 11.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BrandingMockupCard(
    title: String,
    subtitle: String,
    aspectRatio: Float,
    logo: SavedLogo,
    viewModel: LogoViewModel,
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = CyberDarkCard),
        border = borderStroke(0.5.dp, Color.White.copy(alpha = 0.08f))
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text(subtitle, color = Color.Gray, fontSize = 11.sp)
                }
                IconButton(onClick = {
                    viewModel.exportLogo(context, isTransparent = false) { uri ->
                        if (uri != null) {
                            shareImageUri(context, uri)
                        } else {
                            Toast.makeText(context, "Export Failed", Toast.LENGTH_SHORT).show()
                        }
                    }
                }) {
                    Icon(
                        Icons.Default.Share,
                        contentDescription = "Share",
                        tint = CyberCyanAccent
                    )
                }
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(aspectRatio)
                    .background(Color.Black)
            ) {
                content()
            }
        }
    }
}

// --- 7. JERSEY DESIGNER SCREEN ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JerseyDesignerScreen(
    viewModel: LogoViewModel,
    onBack: () -> Unit
) {
    val logo by viewModel.currentEditingLogo.collectAsState()
    val pName by viewModel.jerseyPlayerName.collectAsState()
    val pNum by viewModel.jerseyNumber.collectAsState()
    val jColor by viewModel.jerseyColor.collectAsState()
    val jAccent by viewModel.jerseyAccentColor.collectAsState()

    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("JERSEY DESIGNER", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = CyberPurpleBg)
            )
        },
        containerColor = CyberPurpleBg
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // JERSEY PREVIEW CANVAS
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(260.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Front of Jersey
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        colors = CardDefaults.cardColors(containerColor = Color(android.graphics.Color.parseColor(jColor))),
                        border = borderStroke(2.dp, Color(android.graphics.Color.parseColor(jAccent)))
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.SpaceBetween,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("FRONT", color = Color.Gray, fontSize = 10.sp, modifier = Modifier.padding(top = 8.dp))
                            
                            // Logo Crest
                            Box(modifier = Modifier.size(80.dp)) {
                                LogoPreview(logo = logo.copy(bgType = "solid", bgColor = "#00000000"), modifier = Modifier.fillMaxSize())
                            }

                            // Accent V-neck block
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(0.6f)
                                    .height(10.dp)
                                    .background(Color(android.graphics.Color.parseColor(jAccent)), RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                            )
                        }
                    }

                    // Back of Jersey
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        colors = CardDefaults.cardColors(containerColor = Color(android.graphics.Color.parseColor(jColor))),
                        border = borderStroke(2.dp, Color(android.graphics.Color.parseColor(jAccent)))
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.SpaceBetween,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("BACK", color = Color.Gray, fontSize = 10.sp, modifier = Modifier.padding(top = 8.dp))

                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    pName.uppercase(),
                                    color = Color.White,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 1.sp
                                )
                                Text(
                                    pNum,
                                    color = Color(android.graphics.Color.parseColor(jAccent)),
                                    fontSize = 56.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }

                            Box(modifier = Modifier.height(12.dp))
                        }
                    }
                }
            }

            // CUSTOMIZER PANEL
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = CyberDarkCard),
                    border = borderStroke(0.5.dp, Color.White.copy(alpha = 0.08f))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text("JERSEY CONFIGURATOR", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)

                        OutlinedTextField(
                            value = pName,
                            onValueChange = { if (it.length <= 12) viewModel.updateJersey(it, pNum, jColor, jAccent) },
                            label = { Text("Player Name") },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.White, focusedBorderColor = CyberCyanAccent, unfocusedBorderColor = Color.DarkGray
                            ),
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = pNum,
                            onValueChange = { if (it.length <= 3) viewModel.updateJersey(pName, it, jColor, jAccent) },
                            label = { Text("Jersey Number") },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Color.White, focusedBorderColor = CyberCyanAccent, unfocusedBorderColor = Color.DarkGray
                            ),
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )

                        Text("BASE JERSEY COLOR", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        ColorPickerRow(selectedHex = jColor) { hex ->
                            viewModel.updateJersey(pName, pNum, hex, jAccent)
                        }

                        Text("NEON ACCENT HIGHLIGHT", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        ColorPickerRow(selectedHex = jAccent) { hex ->
                            viewModel.updateJersey(pName, pNum, jColor, hex)
                        }

                        Button(
                            onClick = {
                                Toast.makeText(context, "Esports Jersey ordered in Branding Kit!", Toast.LENGTH_SHORT).show()
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = CyberPinkAccent)
                        ) {
                            Text("SAVE KIT TO BRAND KIT", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

// --- 8. TEAM NAME GENERATOR SCREEN ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NameGeneratorScreen(
    viewModel: LogoViewModel,
    onBack: () -> Unit,
    onUseGeneratedName: (String) -> Unit
) {
    var searchKeyword by remember { mutableStateOf("") }
    val generatedNames by viewModel.generatedNames.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.generateTeamNames("")
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("TEAM NAME GENERATOR", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = CyberPurpleBg)
            )
        },
        containerColor = CyberPurpleBg
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = CyberDarkCard),
                border = borderStroke(0.5.dp, Color.White.copy(alpha = 0.08f))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        "STYLISH CLAN NAME INSTANT GENERATOR",
                        color = CyberCyanAccent,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                    Text(
                        "Enter a key word or team subject to produce aggressive, custom unicode esports formats instantly.",
                        color = Color.LightGray,
                        fontSize = 13.sp
                    )

                    OutlinedTextField(
                        value = searchKeyword,
                        onValueChange = { searchKeyword = it },
                        label = { Text("Subject Keyword (e.g. Wolf, Slayer)") },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color.White, focusedBorderColor = CyberCyanAccent, unfocusedBorderColor = Color.DarkGray
                        ),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Button(
                        onClick = { viewModel.generateTeamNames(searchKeyword) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = CyberPinkAccent)
                    ) {
                        Icon(
                            Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = Color.White
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("GENERATE STYLES", fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text("GENERATED BRAND COMBINATIONS", color = Color.Gray, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(generatedNames) { name ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = CyberDarkCard),
                        border = borderStroke(0.5.dp, Color.White.copy(alpha = 0.08f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                name,
                                color = Color.White,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 16.sp,
                                letterSpacing = 0.5.sp
                            )
                            Row {
                                IconButton(onClick = {
                                    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as android.content.ClipboardManager
                                    val clip = android.content.ClipData.newPlainText("Copied Esport Name", name)
                                    clipboard.setPrimaryClip(clip)
                                    Toast.makeText(context, "Copied to clipboard!", Toast.LENGTH_SHORT).show()
                                }) {
                                    Icon(
                                        Icons.Default.Share,
                                        contentDescription = "Copy",
                                        tint = Color.LightGray
                                    )
                                }
                                IconButton(onClick = {
                                    onUseGeneratedName(name)
                                }) {
                                    Icon(
                                        Icons.Default.Check,
                                        contentDescription = "Use",
                                        tint = CyberCyanAccent
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// --- HELPER EXTENSIONS ---

private fun borderStroke(width: androidx.compose.ui.unit.Dp, color: Color) = 
    androidx.compose.foundation.BorderStroke(width, color)

private fun shareImageUri(context: Context, uri: Uri) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "image/png"
        putExtra(Intent.EXTRA_STREAM, uri)
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    }
    context.startActivity(Intent.createChooser(intent, "Share Esports Branding Graphics"))
}
