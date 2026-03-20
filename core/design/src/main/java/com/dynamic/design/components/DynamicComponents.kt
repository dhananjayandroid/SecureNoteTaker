package com.dynamic.design.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*

// ---------------------------------------------------------------------------
// DESIGN TOKENS (Theme Aware)
// ---------------------------------------------------------------------------
@Composable fun ColorPrimary()        = MaterialTheme.colorScheme.primary
@Composable fun ColorPrimaryLight()   = MaterialTheme.colorScheme.primaryContainer
@Composable fun ColorSurface()        = MaterialTheme.colorScheme.surface
@Composable fun ColorSurfaceVariant() = MaterialTheme.colorScheme.surfaceVariant
@Composable fun ColorSurfaceLow()     = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f)
@Composable fun ColorSurfaceHigh()    = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.8f)
@Composable fun ColorSurfaceHighest() = MaterialTheme.colorScheme.surfaceVariant
@Composable fun ColorOnSurface()      = MaterialTheme.colorScheme.onSurface
@Composable fun ColorOnSurfaceVar()   = MaterialTheme.colorScheme.onSurfaceVariant
@Composable fun ColorOutline()        = MaterialTheme.colorScheme.outline
@Composable fun ColorOutlineVar()     = MaterialTheme.colorScheme.outlineVariant
@Composable fun ColorError()          = MaterialTheme.colorScheme.error
@Composable fun ColorSecContainer()   = MaterialTheme.colorScheme.secondaryContainer
@Composable fun ColorOnSecContainer() = MaterialTheme.colorScheme.onSecondaryContainer
@Composable fun ColorWhite()          = MaterialTheme.colorScheme.surface

// Scaling helper
@Composable
fun Float.scaledSp() = (this * (LocalFontSize.current / 16f)).sp

val LocalFontSize = compositionLocalOf { 16f }

// ---------------------------------------------------------------------------
// LEGACY COMPONENTS (unchanged)
// ---------------------------------------------------------------------------

@Composable
fun DynamicButton(text: String, onClick: () -> Unit, style: String = "primary", modifier: Modifier = Modifier) {
    val baseModifier = modifier
        .fillMaxWidth()
        .padding(vertical = 8.dp)
        .height(56.dp)

    when (style) {
        "primary" -> {
            Button(
                onClick = onClick,
                modifier = baseModifier,
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0047FF))
            ) {
                Text(text = text, color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
        "outline" -> {
            OutlinedButton(
                onClick = onClick,
                modifier = baseModifier,
                shape = RoundedCornerShape(28.dp)
            ) {
                Text(text = text, color = Color.Black)
            }
        }
        "text" -> {
            TextButton(
                onClick = onClick,
                modifier = baseModifier
            ) {
                Text(text = text, color = Color.DarkGray)
            }
        }
        else -> {
            Button(
                onClick = onClick,
                modifier = baseModifier
            ) {
                Text(text = text)
            }
        }
    }
}

@Composable
fun DynamicText(text: String, style: String_Type = "body") {
    val textStyle = when(style) {
        "h1" -> MaterialTheme.typography.headlineLarge
        "h2" -> MaterialTheme.typography.headlineMedium
        else -> MaterialTheme.typography.bodyLarge
    }
    Text(
        text = text,
        style = textStyle,
        modifier = Modifier.padding(vertical = 8.dp)
    )
}

@Composable
fun DynamicTextField(
    hint: String,
    value: String,
    onValueChange: (String) -> Unit,
    isPassword: Boolean = false
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(hint) },
        visualTransformation = if (isPassword) PasswordVisualTransformation() else VisualTransformation.None,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    )
}

@Composable
fun DynamicLoader() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator()
    }
}

@Composable
fun DynamicError(error: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = "Error: $error")
    }
}

@Composable
fun DynamicContainer(content: @Composable () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        content()
    }
}

typealias String_Type = String

@Composable
fun HeroHeader(title: String, subtitle: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(Color(0xFFE3E8FF), RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text("Editorial Canvas", color = Color.Gray)
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.displaySmall,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            color = Color.Gray
        )
    }
}

@Composable
fun PinPad(
    onPinComplete: (String) -> Unit,
    onBiometricClick: () -> Unit,
    onForgotClick: () -> Unit
) {
    var pin by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(vertical = 16.dp)
        ) {
            for (i in 0 until 4) {
                val color = if (i < pin.length) Color(0xFF0047FF) else Color(0xFFE0E0E0)
                Box(
                    modifier = Modifier
                        .size(12.dp)
                        .background(color, CircleShape)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        val keys = listOf(
            "1", "2", "3",
            "4", "5", "6",
            "7", "8", "9",
            "BIO", "0", "DEL"
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier.padding(horizontal = 32.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(keys.size) { index ->
                val key = keys[index]
                Box(
                    modifier = Modifier
                        .aspectRatio(1f)
                        .clickable(
                            onClick = {
                                if (key == "DEL") {
                                    if (pin.isNotEmpty()) pin = pin.dropLast(1)
                                } else if (key == "BIO") {
                                    onBiometricClick()
                                } else {
                                    if (pin.length < 4) {
                                        pin += key
                                        if (pin.length == 4) {
                                            onPinComplete(pin)
                                            pin = ""
                                        }
                                    }
                                }
                            },
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() }
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    when (key) {
                        "BIO" -> Text("BIO", style = MaterialTheme.typography.titleMedium, color = Color(0xFF0047FF))
                        "DEL" -> Text("DEL", style = MaterialTheme.typography.titleMedium, color = Color.Gray)
                        else  -> Text(text = key, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        TextButton(onClick = onForgotClick) {
            Text("Forgot PIN?", color = Color(0xFF0047FF), fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .background(Color(0xFFF5F5F5), RoundedCornerShape(16.dp))
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Text("🔒 End-to-End Encrypted Node", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
        }
        Spacer(modifier = Modifier.height(16.dp))
    }
}

// ---------------------------------------------------------------------------
// DATA MODEL for notes passed through UI
// ---------------------------------------------------------------------------

data class NoteItem(
    val id: Long = 0L,
    val title: String,
    val content: String,
    val tag: String = "",
    val color: String = "",
    val timeAgo: String = ""
)

// ---------------------------------------------------------------------------
// CURATOR DASHBOARD
// ---------------------------------------------------------------------------

@Composable
fun CuratorDashboard(
    notes: List<NoteItem>,
    onAddNote: () -> Unit,
    onEditNote: (NoteItem) -> Unit,
    onSettings: () -> Unit
) {
    val filterChips = listOf("Recent", "Favorites", "Work", "Ideas", "Archive")
    var selectedFilter by remember { mutableStateOf("Recent") }
    var searchQuery by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize().background(ColorPrimary())) {
        Column(modifier = Modifier.fillMaxSize()) {
            // ── Top App Bar ──────────────────────────────────────────────
            Surface(
                color = ColorSurface().copy(alpha = 0.92f),
                tonalElevation = 0.dp,
                shadowElevation = 0.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "Menu",
                            tint = ColorPrimary(),
                            modifier = Modifier
                                .size(24.dp)
                                .clickable { }
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            text = "The Curator",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 22.sp,
                            color = ColorSurface(),
                            letterSpacing = (-0.5).sp
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        IconButton(onClick = { }) {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "Search",
                                tint = ColorPrimary()                             )
                        }
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(ColorSurfaceHighest()),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("JV", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = ColorOnSurface())
                        }
                    }
                }
            }

            // ── Scrollable Content ────────────────────────────────────────
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f),
                contentPadding = PaddingValues(bottom = 160.dp)
            ) {
                // Workspace header
                item {
                    Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)) {
                        Text(
                            text = "WORKSPACE OVERVIEW",
                            fontSize = 10f.scaledSp(),
                            fontWeight = FontWeight.Bold,
                            color = ColorPrimary(),
                            letterSpacing = 1.5.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "All Notes",
                            fontSize = 42f.scaledSp(),
                            fontWeight = FontWeight.ExtraBold,
                            color = ColorSurface(),
                            letterSpacing = (-1).sp,
                            lineHeight = 46f.scaledSp()
                        )
                    }
                }

                // Search bar
                item {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text("Search your archive...", color = ColorOnSurfaceVar().copy(0.6f), fontSize = 14f.scaledSp()) },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = null,
                                tint = ColorPrimary()
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 8.dp),
                        shape = RoundedCornerShape(20.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedContainerColor = ColorSurfaceLow(),
                            focusedContainerColor = ColorSurfaceLow(),
                            unfocusedBorderColor = Color.Transparent,
                            focusedBorderColor = ColorPrimary().copy(0.3f),
                            focusedTextColor = ColorOnSurface(),
                            unfocusedTextColor = ColorOnSurface()
                        ),
                        singleLine = true
                    )
                }

                // Filter chips
                item {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(filterChips) { chip ->
                            val isSelected = chip == selectedFilter
                            val bgColor by animateColorAsState(
                                if (isSelected) ColorPrimary() else ColorSurfaceLow(),
                                animationSpec = tween(250), label = "chipBg"
                            )
                            val textColor by animateColorAsState(
                                if (isSelected) Color.White else ColorOnSurfaceVar(),
                                animationSpec = tween(250), label = "chipText"
                            )
                            Box(
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(bgColor)
                                    .clickable { selectedFilter = chip }
                                    .padding(horizontal = 18.dp, vertical = 10.dp)
                            ) {
                                Text(
                                    text = chip,
                                    color = textColor,
                                    fontSize = 13f.scaledSp(),
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }

                // Featured hero card
                item {
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 20.dp)
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(28.dp))
                            .background(
                                Brush.linearGradient(listOf(ColorPrimary(), ColorPrimaryLight()))
                            )
                            .padding(28.dp)
                    ) {
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(Color.White.copy(alpha = 0.2f))
                                        .padding(horizontal = 10.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        "FEATURED IDEA",
                                        color = Color.White,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        letterSpacing = 1.sp
                                    )
                                }
                                Icon(
                                    imageVector = Icons.Default.MoreHoriz,
                                    contentDescription = "More",
                                    tint = Color.White.copy(0.6f)
                                )
                            }
                            Spacer(modifier = Modifier.height(20.dp))
                            Text(
                                "Project Brainstorm: The AI Curator Engine",
                                color = Color.White,
                                fontSize = 24f.scaledSp(),
                                fontWeight = FontWeight.ExtraBold,
                                lineHeight = 30f.scaledSp(),
                                letterSpacing = (-0.5).sp
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                "Initial thoughts on shifting the interface from a grid to an editorial flow that adapts to user context...",
                                color = Color(0xFFC6D0FF),
                                fontSize = 15f.scaledSp(),
                                lineHeight = 22f.scaledSp()
                            )
                            Spacer(modifier = Modifier.height(24.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row {
                                    Box(modifier = Modifier.size(28.dp).clip(CircleShape).background(ColorSurfaceVariant()).border(2.dp, ColorPrimaryLight(), CircleShape))
                                    Box(modifier = Modifier.size(28.dp).offset(x = (-8).dp).clip(CircleShape).background(ColorSurfaceHigh()).border(2.dp, ColorPrimaryLight(), CircleShape))
                                }
                                Text("2m ago", color = Color.White.copy(0.7f), fontSize = 12f.scaledSp(), fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }

                // Notes from DB (dynamic)
                if (notes.isNotEmpty()) {
                    items(notes) { note ->
                        NoteCard(note = note, onEdit = { onEditNote(note) })
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                } else {
                    // Fallback static cards
                    item { StaticNoteCards(onEdit = { onEditNote(NoteItem(title = "Sample", content = "")) }) }
                }

                // Quote card
                item {
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 20.dp)
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(28.dp))
                            .background(ColorSurfaceLow())
                            .border(1.dp, ColorOnSurfaceVar().copy(0.1f), RoundedCornerShape(28.dp))
                            .padding(32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("❝", fontSize = 40f.scaledSp(), color = ColorPrimary().copy(0.3f))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                "\"Complexity is the enemy of execution.\"",
                                color = ColorOnSurfaceVar(),
                                fontSize = 16f.scaledSp(),
                                fontWeight = FontWeight.SemiBold,
                                fontStyle = FontStyle.Italic,
                                textAlign = TextAlign.Center,
                                lineHeight = 24f.scaledSp()
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Divider(color = ColorOnSurfaceVar().copy(0.2f))
                            Spacer(modifier = Modifier.height(12.dp))
                            Text("DAILY INSPIRATION", color = ColorPrimary(), fontSize = 10f.scaledSp(), letterSpacing = 1.5.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }

        // ── FAB ──────────────────────────────────────────────────────────
        FloatingActionButton(
            onClick = onAddNote,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 24.dp, bottom = 100.dp),
            shape = CircleShape,
            containerColor = ColorPrimary(),
            contentColor = Color.White,
            elevation = FloatingActionButtonDefaults.elevation(8.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Add Note",
                modifier = Modifier.size(32.dp)
            )
        }

        // ── Bottom Navigation ─────────────────────────────────────────────
        Surface(
            modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth(),
            color = ColorSurface().copy(alpha = 0.95f),
            shadowElevation = 8.dp,
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 12.dp)
                    .padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                BottomNavItem(icon = Icons.Default.Description, label = "Notes", isActive = true, onClick = {})
                BottomNavItem(icon = Icons.Default.FolderOpen,   label = "Folders", isActive = false, onClick = {})
                BottomNavItem(icon = Icons.Default.StarOutline,  label = "Saved", isActive = false, onClick = {})
                BottomNavItem(icon = Icons.Default.Settings,     label = "Settings", isActive = false, onClick = onSettings)
            }
        }
    }
}

@Composable
private fun NoteCard(note: NoteItem, onEdit: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .clip(RoundedCornerShape(24.dp))
            .clickable { onEdit() },
        color = ColorSurface(),
        shadowElevation = 1.dp,
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = note.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 17f.scaledSp(),
                    color = ColorSurface(),
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = "Edit",
                    tint = ColorOnSurface().copy(0.5f),
                    modifier = Modifier.size(18.dp).clickable { onEdit() }
                )
            }
            if (note.content.isNotEmpty()) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = note.content,
                    color = ColorOnSurfaceVar(),
                    fontSize = 14f.scaledSp(),
                    maxLines = 3,
                    lineHeight = 20f.scaledSp()
                )
            }
            Spacer(modifier = Modifier.height(14.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (note.tag.isNotEmpty()) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(ColorSurfaceVariant())
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(note.tag.uppercase(), fontSize = 10f.scaledSp(), fontWeight = FontWeight.Bold, color = ColorOnSurfaceVar())
                    }
                }
                Text(note.timeAgo.ifEmpty { "just now" }, fontSize = 11f.scaledSp(), color = ColorOutline())
            }
        }
    }
}

@Composable
private fun StaticNoteCards(onEdit: () -> Unit) {
    Column {
        // Grocery card
        NoteCard(
            note = NoteItem(
                title = "Grocery List",
                content = "Organic almond milk, Sourdough bread, Avocados (x3), Greek yogurt, Sea salt...",
                tag = "Personal",
                timeAgo = "15m ago"
            ),
            onEdit = onEdit
        )
        Spacer(modifier = Modifier.height(12.dp))
        // Q4 strategy card
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .clip(RoundedCornerShape(24.dp)),
            color = ColorSurface(), shape = RoundedCornerShape(24.dp), shadowElevation = 1.dp
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween, Alignment.CenterVertically) {
                    Text("Q4 Strategy Prep", fontWeight = FontWeight.Bold, fontSize = 17f.scaledSp(), color = ColorOnSurface())
                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = ColorPrimary(), modifier = Modifier.size(20.dp))
                }
                Spacer(Modifier.height(14.dp))
                ChecklistItem("Analyze user feedback", checked = false)
                ChecklistItem("Draft resource roadmap", checked = false)
                ChecklistItem("Schedule sync call", checked = true)
                Spacer(Modifier.height(14.dp))
                Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween, Alignment.CenterVertically) {
                    Box(Modifier.clip(RoundedCornerShape(6.dp)).background(ColorPrimary().copy(0.5f)).padding(horizontal = 10.dp, vertical = 4.dp)) {
                        Text("WORK", fontSize = 10f.scaledSp(), fontWeight = FontWeight.Bold, color = ColorWhite())
                    }
                    Text("4h ago", fontSize = 11f.scaledSp(), color = ColorOutline())
                }
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
    }
}

@Composable
private fun ChecklistItem(label: String, checked: Boolean) {
    Row(
        modifier = Modifier.padding(vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(20.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(if (checked) ColorPrimary() else Color.Transparent)
                .border(2.dp, if (checked) ColorPrimary() else ColorOutline().copy(0.3f), RoundedCornerShape(4.dp)),
            contentAlignment = Alignment.Center
        ) {
            if (checked) {
                Icon(Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
            }
        }
        Spacer(Modifier.width(12.dp))
        Text(
            label,
            fontSize = 14f.scaledSp(),
            color = ColorOnSurfaceVar(),
            textDecoration = if (checked) TextDecoration.LineThrough else TextDecoration.None
        )
    }
}

@Composable
private fun BottomNavItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    isActive: Boolean,
    onClick: () -> Unit
) {
    val color = if (isActive) ColorPrimary() else ColorOutlineVar()
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Icon(imageVector = icon, contentDescription = label, tint = color, modifier = Modifier.size(24.dp))
        Spacer(Modifier.height(2.dp))
        Text(label.uppercase(), fontSize = 9f.scaledSp(), color = color, fontWeight = FontWeight.Bold, letterSpacing = 0.8.sp)
    }
}

// ---------------------------------------------------------------------------
// CURATOR ADD / EDIT NOTE
// ---------------------------------------------------------------------------

@Composable
fun CuratorAddNote(
    initialTitle: String = "",
    initialContent: String = "",
    mode: String = "add",
    actionSave: String = "ACTION_SAVE_NOTE",
    onSave: (title: String, content: String) -> Unit,
    onBack: () -> Unit
) {
    var title by remember(initialTitle) { mutableStateOf(initialTitle) }
    var content by remember(initialContent) { mutableStateOf(initialContent) }

    Box(modifier = Modifier.fillMaxSize().background(ColorPrimary())) {
        Column(modifier = Modifier.fillMaxSize()) {
            // ── Top Bar ─────────────────────────────────────────────────
            Surface(color = ColorSurface(), shadowElevation = 0.dp) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = ColorPrimary())
                        }
                        Text(
                            text = "The Curator",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 18.sp,
                            color = ColorSurface(),
                            letterSpacing = (-0.5).sp
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        TextButton(onClick = { onSave(title, content) }) {
                            Text("Save", color = ColorSurface(), fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        }
                        IconButton(onClick = { }) {
                            Icon(Icons.Default.MoreVert, contentDescription = "More", tint = ColorPrimary())
                        }
                    }
                }
            }

            // ── Editor body ──────────────────────────────────────────────
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp)
                    .padding(bottom = 100.dp)
            ) {
                Spacer(Modifier.height(8.dp))

                // AI spark button
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Brush.linearGradient(listOf(ColorPrimary(), ColorPrimaryLight())))
                        .clickable { }
                        .padding(horizontal = 18.dp, vertical = 10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text("Spark Inspiration", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13f.scaledSp())
                    }
                }

                Spacer(Modifier.height(28.dp))

                // Title input
                BasicNoBorderTextField(
                    value = title,
                    onValueChange = { title = it },
                    placeholder = "Project Brainstorm",
                    textStyle = androidx.compose.ui.text.TextStyle(
                        fontSize = 40f.scaledSp(),
                        fontWeight = FontWeight.ExtraBold,
                        color = if (title.isEmpty()) ColorOnSurfaceVar().copy(0.6f) else ColorOnSurface(),
                        letterSpacing = (-1).sp,
                        lineHeight = 46f.scaledSp()
                    )
                )

                // Meta info row
                Row(
                    modifier = Modifier.padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val now = java.text.SimpleDateFormat("MMMM d, h:mm a", java.util.Locale.getDefault()).format(java.util.Date())
                    Text(now, color = ColorOutline(), fontSize = 11f.scaledSp(), fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.FolderOpen, contentDescription = null, tint = ColorOutline(), modifier = Modifier.size(14.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Work / Strategy", color = ColorOutline(), fontSize = 11f.scaledSp(), fontWeight = FontWeight.Bold, letterSpacing = 0.5.sp)
                    }
                }

                Spacer(Modifier.height(12.dp))

                // Content Input
                BasicNoBorderTextField(
                    value = content,
                    onValueChange = { content = it },
                    placeholder = "Start writing...",
                    textStyle = androidx.compose.ui.text.TextStyle(
                        fontSize = 18f.scaledSp(),
                        color = ColorOnSurfaceVar(),
                        lineHeight = 28f.scaledSp()
                    ),
                    minLines = 8
                )

                Spacer(Modifier.height(24.dp))
            }
        }

        // ── Formatting Toolbar ───────────────────────────────────────────
        Surface(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, bottom = 20.dp),
            color = ColorWhite().copy(alpha = 0.9f),
            shadowElevation = 12.dp,
            shape = CircleShape
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row {
                    ToolbarIconButton(icon = Icons.Default.FormatBold,          label = "Bold")
                    ToolbarIconButton(icon = Icons.Default.FormatItalic,        label = "Italic")
                    ToolbarIconButton(icon = Icons.AutoMirrored.Filled.FormatListBulleted,  label = "List")
                    ToolbarIconButton(icon = Icons.Default.Checklist,           label = "Checklist")
                    Box(modifier = Modifier.width(1.dp).height(24.dp).background(ColorOnSurfaceVar().copy(0.3f)))
                    ToolbarIconButton(icon = Icons.Default.Link,                label = "Link")
                    ToolbarIconButton(icon = Icons.Default.PhotoCamera,         label = "Camera")
                }
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Brush.linearGradient(listOf(ColorPrimary(), ColorPrimaryLight())))
                        .clickable { onSave(title, content) }
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.AutoFixHigh,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(Modifier.width(6.dp))
                        Text("SUMMARIZE", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 11.sp, letterSpacing = 0.5.sp)
                    }
                }
            }
        }
    }
}

@Composable
private fun BasicNoBorderTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    textStyle: androidx.compose.ui.text.TextStyle,
    minLines: Int = 1
) {
    androidx.compose.foundation.text.BasicTextField(
        value = value,
        onValueChange = onValueChange,
        textStyle = textStyle.copy(color = ColorOnSurface()),
        modifier = Modifier.fillMaxWidth(),
        minLines = minLines,
        decorationBox = { inner ->
            if (value.isEmpty()) {
                Text(text = placeholder, style = textStyle.copy(color = ColorOnSurfaceVar().copy(0.6f)))
            }
            inner()
        }
    )
}

@Composable
private fun ToolbarIconButton(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String) {
    IconButton(onClick = { }, modifier = Modifier.size(40.dp)) {
        Icon(imageVector = icon, contentDescription = label, tint = ColorOnSurfaceVar(), modifier = Modifier.size(20.dp))
    }
}

// ---------------------------------------------------------------------------
// CURATOR SETTINGS
// ---------------------------------------------------------------------------

@Composable
fun CuratorSettings(
    themeMode: Int,
    biometricEnabled: Boolean,
    isAutoSaveEnabled: Boolean,
    defaultNoteType: String,
    language: String,
    fontSize: Float,
    onThemeChange: (Int) -> Unit,
    onBiometricToggle: () -> Unit,
    onToggleAutoSave: () -> Unit,
    onLanguageChange: () -> Unit,
    onNoteTypeChange: () -> Unit,
    onFontSizeChange: (Float) -> Unit,
    onChangePIN: () -> Unit,
    onSignOut: () -> Unit,
    onBack: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize().background(ColorPrimary())) {
        Column(modifier = Modifier.fillMaxSize()) {
            // ── Top Bar ─────────────────────────────────────────────────
            Surface(color = ColorOnSurface()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu", tint = ColorPrimary())
                        }
                        Text(
                            text = "Settings",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 22.sp,
                            color = ColorSurface(),
                            letterSpacing = (-0.5).sp
                        )
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.AccountCircle, contentDescription = "Profile", tint = ColorPrimary())
                    }
                }
                Divider(color = ColorOnSurfaceVar().copy(0.1f))
            }

            // ── Scrollable Settings ──────────────────────────────────────
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 120.dp)
            ) {
                Spacer(Modifier.height(24.dp))

                // ── Account Section ──────────────────────────────────────
                SettingsSectionHeader("Account")
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = ColorSurface(),
                    shape = RoundedCornerShape(20.dp),
                    shadowElevation = 1.dp
                ) {
                    Row(
                        modifier = Modifier.padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box {
                                Box(
                                    modifier = Modifier
                                        .size(60.dp)
                                        .clip(CircleShape)
                                        .background(Brush.linearGradient(listOf(ColorPrimary(), ColorPrimaryLight()))),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("JV", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 20.sp)
                                }
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.BottomEnd)
                                        .clip(CircleShape)
                                        .background(ColorPrimary())
                                        .padding(horizontal = 5.dp, vertical = 2.dp)
                                ) {
                                    Text("PRO", color = Color.White, fontSize = 7.sp, fontWeight = FontWeight.ExtraBold)
                                }
                            }
                            Spacer(Modifier.width(16.dp))
                            Column {
                                Text("Julian Voss", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = ColorOnSurface())
                                Text("julian.voss@curator.io", fontSize = 13.sp, color = ColorOnSurfaceVar())
                            }
                        }
                        TextButton(onClick = { }) {
                            Text("Edit\nProfile", color = ColorSurface(), fontWeight = FontWeight.SemiBold, fontSize = 13.sp, textAlign = TextAlign.Center)
                        }
                    }
                }

                Spacer(Modifier.height(28.dp))

                // ── Appearance Section ───────────────────────────────────
                SettingsSectionHeader("Appearance")
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = ColorSurfaceLow(),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Column {
                        // Theme picker
                        Row(
                            modifier = Modifier.padding(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            ThemeCard(label = "LIGHT",  previewColor = Color(0xFFFCF9F8), selected = themeMode == 1, onClick = { onThemeChange(1) }, modifier = Modifier.weight(1f))
                            ThemeCard(label = "DARK",   previewColor = Color(0xFF313030), selected = themeMode == 2, onClick = { onThemeChange(2) }, modifier = Modifier.weight(1f))
                            ThemeCard(label = "SYSTEM", isGradient = true,                selected = themeMode == 0, onClick = { onThemeChange(0) }, modifier = Modifier.weight(1f))
                        }
                        // Font size slider
                        Divider(color = ColorOnSurfaceVar().copy(0.1f))
                        Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 18.dp)) {
                            Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween) {
                                Text("Font size", fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = ColorOnSurface())
                                Text("${fontSize.toInt()}px", color = ColorPrimary(), fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            }
                            Spacer(Modifier.height(12.dp))
                            Slider(
                                value = fontSize,
                                onValueChange = onFontSizeChange,
                                valueRange = 12f..24f,
                                colors = SliderDefaults.colors(thumbColor = ColorPrimary(), activeTrackColor = ColorPrimary()),
                                modifier = Modifier.fillMaxWidth()
                            )
                            Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween) {
                                Text("SMALL", fontSize = 10.sp, color = ColorOnSurfaceVar(), fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                                Text("LARGE", fontSize = 10.sp, color = ColorOnSurfaceVar(), fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                            }
                        }
                    }
                }

                Spacer(Modifier.height(28.dp))

                // ── Editor Preferences ───────────────────────────────────
                SettingsSectionHeader("Editor Preferences")
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = ColorSurface(),
                    shape = RoundedCornerShape(20.dp),
                    shadowElevation = 1.dp
                ) {
                    Column {
                        SettingsRowChevron(
                            icon = Icons.AutoMirrored.Filled.Article,
                            title = "Default note type",
                            subtitle = defaultNoteType,
                            onClick = onNoteTypeChange
                        )
                        Divider(color = ColorOnSurfaceVar().copy(0.08f), modifier = Modifier.padding(horizontal = 16.dp))
                        SettingsRowToggle(
                            icon = Icons.Default.Sync,
                            title = "Auto-save",
                            subtitle = "Save changes every 30 seconds",
                            checked = isAutoSaveEnabled,
                            onToggle = { onToggleAutoSave() }
                        )
                        Divider(color = ColorOnSurfaceVar().copy(0.08f), modifier = Modifier.padding(horizontal = 16.dp))
                        SettingsRowChevron(
                            icon = Icons.Default.Language,
                            title = "Language",
                            subtitle = language,
                            onClick = onLanguageChange
                        )
                    }
                }

                Spacer(Modifier.height(28.dp))

                // ── Security Section ─────────────────────────────────────
                SettingsSectionHeader("Security")
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    // Change PIN card
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(20.dp))
                            .clickable { onChangePIN() },
                        color = ColorSurface(),
                        shape = RoundedCornerShape(20.dp),
                        shadowElevation = 1.dp
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Icon(
                                imageVector = Icons.Default.LockReset,
                                contentDescription = null,
                                tint = ColorPrimary(),
                                modifier = Modifier.size(26.dp)
                            )
                            Spacer(Modifier.height(14.dp))
                            Text("Change PIN", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = ColorOnSurface())
                            Text("Update your 6-digit access code", fontSize = 12.sp, color = ColorOnSurfaceVar(), modifier = Modifier.padding(top = 3.dp))
                        }
                    }
                    // Biometric card
                    Surface(
                        modifier = Modifier.weight(1f),
                        color = ColorSurface(),
                        shape = RoundedCornerShape(20.dp),
                        shadowElevation = 1.dp
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween, Alignment.Top) {
                                Icon(
                                    imageVector = Icons.Default.Fingerprint,
                                    contentDescription = null,
                                    tint = ColorPrimary(),
                                    modifier = Modifier.size(26.dp)
                                )
                                Switch(
                                    checked = biometricEnabled,
                                    onCheckedChange = { onBiometricToggle() },
                                    colors = SwitchDefaults.colors(
                                        checkedThumbColor = Color.White,
                                        checkedTrackColor = ColorPrimary(),
                                        uncheckedThumbColor = Color.White,
                                        uncheckedTrackColor = ColorSurfaceHighest()
                                    )
                                )
                            }
                            Spacer(Modifier.height(10.dp))
                            Text("Biometric Unlock", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = ColorOnSurface())
                            Text("Use FaceID or Fingerprint", fontSize = 12.sp, color = ColorOnSurfaceVar(), modifier = Modifier.padding(top = 3.dp))
                        }
                    }
                }
                Spacer(Modifier.height(12.dp))
                // Auto-lock timeout
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = ColorSurface(),
                    shape = RoundedCornerShape(20.dp),
                    shadowElevation = 1.dp
                ) {
                    Row(
                        modifier = Modifier.padding(20.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Timer, contentDescription = null, tint = ColorPrimary(), modifier = Modifier.size(24.dp))
                            Spacer(Modifier.width(16.dp))
                            Column {
                                Text("Auto-lock timeout", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = ColorOnSurface())
                                Text("After 5 minutes of inactivity", fontSize = 12.sp, color = ColorOnSurfaceVar())
                            }
                        }
                        Icon(Icons.Default.ExpandMore, contentDescription = null, tint = ColorOnSurfaceVar())
                    }
                }

                Spacer(Modifier.height(28.dp))

                // ── Sign Out ─────────────────────────────────────────────
                OutlinedButton(
                    onClick = onSignOut,
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, ColorOutline().copy(0.3f)),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = ColorWhite())
                ) {
                    Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(8.dp))
                    Text("Sign Out", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
            }
        }

        // ── Bottom Navigation ─────────────────────────────────────────────
        Surface(
            modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth(),
            color = ColorSurface().copy(alpha = 0.95f),
            shadowElevation = 8.dp,
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 12.dp)
                    .padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                BottomNavItem(icon = Icons.Default.Description,   label = "Notes",    isActive = false, onClick = onBack)
                BottomNavItem(icon = Icons.Default.Search,        label = "Search",   isActive = false, onClick = {})
                BottomNavItem(icon = Icons.Default.Inventory2,    label = "Archive",  isActive = false, onClick = {})
                BottomNavItem(icon = Icons.Default.Settings,      label = "Settings", isActive = true,  onClick = {})
            }
        }
    }
}

@Composable
private fun SettingsSectionHeader(title: String) {
    Text(
        text = title,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18f.scaledSp(),
        color = ColorSurface(),
        modifier = Modifier.padding(start = 4.dp, bottom = 12.dp),
        letterSpacing = (-0.3).sp
    )
}

@Composable
private fun ThemeCard(
    label: String,
    previewColor: Color = Color.Transparent,
    isGradient: Boolean = false,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val borderColor by animateColorAsState(
        if (selected) ColorPrimary() else Color.Transparent,
        animationSpec = tween(200), label = "themeBorder"
    )
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(ColorWhite())
            .border(2.dp, borderColor, RoundedCornerShape(14.dp))
            .clickable { onClick() }
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(
                    if (isGradient)
                        Brush.linearGradient(listOf(Color(0xFFFCF9F8), Color(0xFF313030)))
                    else
                        Brush.linearGradient(listOf(previewColor, previewColor))
                )
                .border(1.dp, ColorOnSurfaceVar().copy(0.3f), RoundedCornerShape(8.dp))
        )
        Spacer(Modifier.height(8.dp))
        Text(
            label,
            fontSize = 11f.scaledSp(),
            fontWeight = FontWeight.Bold,
            color = if (selected) ColorPrimary() else ColorOnSurfaceVar(),
            letterSpacing = 0.5.sp
        )
    }
}

@Composable
private fun SettingsRowChevron(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 20.dp, vertical = 18.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(ColorSecContainer().copy(0.3f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = ColorOnSecContainer(), modifier = Modifier.size(20.dp))
            }
            Spacer(Modifier.width(14.dp))
            Column {
                Text(title, fontWeight = FontWeight.SemiBold, fontSize = 14f.scaledSp(), color = ColorOnSurface())
                Text(subtitle, fontSize = 12f.scaledSp(), color = ColorOnSurfaceVar())
            }
        }
        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = ColorOnSurfaceVar())
    }
}

@Composable
private fun SettingsRowToggle(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    checked: Boolean,
    onToggle: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(ColorSecContainer().copy(0.3f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = ColorOnSecContainer(), modifier = Modifier.size(20.dp))
            }
            Spacer(Modifier.width(14.dp))
            Column {
                Text(title, fontWeight = FontWeight.SemiBold, fontSize = 14f.scaledSp(), color = ColorOnSurface())
                Text(subtitle, fontSize = 12f.scaledSp(), color = ColorOnSurfaceVar())
            }
        }
        Switch(
            checked = checked,
            onCheckedChange = onToggle,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = ColorPrimary(),
                uncheckedThumbColor = Color.White,
                uncheckedTrackColor = ColorSurfaceHighest()
            )
        )
    }
}
