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
@Composable fun ColorPrimaryContainer()   = Color(0xFF004adf)  // For featured cards
@Composable fun ColorSecondaryContainer() = MaterialTheme.colorScheme.secondaryContainer
@Composable fun ColorOnSecondary()        = MaterialTheme.colorScheme.onSecondary
@Composable fun ColorTertiary()           = MaterialTheme.colorScheme.tertiary
@Composable fun ColorTertiaryContainer()  = MaterialTheme.colorScheme.tertiaryContainer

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
            .fillMaxSize(),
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
// REUSABLE TOP APP BAR
// ---------------------------------------------------------------------------

/**
 * Shared top bar used across Dashboard, AddNote, Settings and Edit screens.
 * Shows back arrow when [onBack] is non-null, Save text when [onSave] is non-null,
 * MoreVert when [onMoreMenu] is non-null, Search icon when [onSearch] is non-null.
 */
@Composable
fun CuratorTopBar(
    title: String,
    onBack: (() -> Unit)? = null,
    onSave: (() -> Unit)? = null,
    onDelete: (() -> Unit)? = null,
    onMoreMenu: (() -> Unit)? = null,
    onSearch: (() -> Unit)? = null,
    showAvatar: Boolean = false
) {
    var showMenu by remember { mutableStateOf(false) }
    Surface(
        color = ColorSurface().copy(alpha = 0.94f),
        shadowElevation = 0.dp,
        tonalElevation = 0.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Left side: back arrow + title
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (onBack != null) {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = ColorOnSurface()
                        )
                    }
                } else {
                    IconButton(onClick = {}) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "Menu",
                            tint = ColorOnSurface()
                        )
                    }
                }
                Text(
                    text = title,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 20.sp,
                    color = ColorOnSurface(),
                    letterSpacing = (-0.5).sp
                )
            }
            // Right side: actions
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                if (onSearch != null) {
                    IconButton(onClick = onSearch) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Search",
                            tint = ColorOnSurface()
                        )
                    }
                }
                if (onSave != null) {
                    TextButton(onClick = onSave) {
                        Text(
                            "Save",
                            color = ColorPrimary(),
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                }
                if (showAvatar) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.linearGradient(
                                    listOf(ColorPrimary(), Color(0xFF004ADF))
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("JV", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                }
                if (onMoreMenu != null || onDelete != null) {
                    Box {
                        IconButton(onClick = { 
                            if (onDelete != null && onMoreMenu == null) {
                                showMenu = true
                            } else {
                                onMoreMenu?.invoke()
                            }
                        }) {
                            Icon(
                                imageVector = Icons.Default.MoreVert,
                                contentDescription = "More",
                                tint = ColorOnSurface()
                            )
                        }
                        
                        if (onDelete != null) {
                            DropdownMenu(
                                expanded = showMenu,
                                onDismissRequest = { showMenu = false },
                                modifier = Modifier.background(ColorSurface())
                            ) {
                                DropdownMenuItem(
                                    text = { Text("Delete Note", color = ColorError()) },
                                    onClick = {
                                        showMenu = false
                                        onDelete()
                                    },
                                    leadingIcon = {
                                        Icon(Icons.Default.Delete, contentDescription = null, tint = ColorError())
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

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

    Box(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        Column(modifier = Modifier.fillMaxSize()) {
            // ── Top App Bar ──────────────────────────────────────────────
            CuratorTopBar(
                title = "The Curator",
                onSearch = {},
                showAvatar = true
            )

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
                            color = ColorOnSurface(),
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
                                Brush.linearGradient(listOf(Color(0xFF004adf), Color(0xFF0037aa)))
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
                                color = Color(0xFFc6d0ff),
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
                    color = ColorOnSurface(),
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
                val formattedContent = parseMarkdown(note.content, ColorPrimary(), ColorOnSurfaceVar())
                Text(
                    text = formattedContent,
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
        // Minimal card with shopping icon
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .clip(RoundedCornerShape(24.dp)),
            color = Color(0xFFffffff),
            shadowElevation = 1.dp,
            shape = RoundedCornerShape(24.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(ColorSecContainer())
                            .padding(10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.ShoppingBasket,
                            contentDescription = "Shopping",
                            tint = ColorOnSecContainer(),
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "Star",
                        tint = ColorOutlineVar(),
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Grocery List",
                    fontWeight = FontWeight.Bold,
                    fontSize = 17f.scaledSp(),
                    color = ColorOnSurface()
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Organic almond milk, Sourdough...",
                    color = ColorOnSurfaceVar(),
                    fontSize = 14f.scaledSp(),
                    maxLines = 2,
                    lineHeight = 20f.scaledSp()
                )
                Spacer(modifier = Modifier.height(14.dp))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(ColorSurfaceVariant())
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text("PERSONAL", fontSize = 10f.scaledSp(), fontWeight = FontWeight.Bold, color = ColorOnSurfaceVar())
                }
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        // Image snippet card
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .clip(RoundedCornerShape(24.dp)),
            color = Color(0xFFffffff),
            shadowElevation = 1.dp,
            shape = RoundedCornerShape(24.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(
                            Brush.linearGradient(
                                listOf(Color(0xFFE0E0E0), Color(0xFFBDBDBD))
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Image placeholder", color = ColorOnSurfaceVar().copy(0.6f), fontSize = 14f.scaledSp())
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Meeting Notes: Design Sync",
                        fontWeight = FontWeight.Bold,
                        fontSize = 17f.scaledSp(),
                        color = ColorOnSurface(),
                        modifier = Modifier.weight(1f)
                    )
                    Icon(
                        imageVector = Icons.Default.AttachFile,
                        contentDescription = "Attachment",
                        tint = ColorOnSurfaceVar(),
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(ColorPrimary())
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Today, 2:30 PM",
                        color = ColorOnSurfaceVar(),
                        fontSize = 13f.scaledSp()
                    )
                }
            }
        }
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
    onDelete: (() -> Unit)? = null,
    onBack: () -> Unit
) {
    var title by remember(initialTitle) { mutableStateOf(initialTitle) }
    var contentValue by remember(initialContent) { mutableStateOf(androidx.compose.ui.text.input.TextFieldValue(initialContent)) }
    
    var showLinkDialog by remember { mutableStateOf(false) }
    var linkUrl by remember { mutableStateOf("https://") }
    var linkText by remember { mutableStateOf("") }

    val imagePickerLauncher = androidx.activity.compose.rememberLauncherForActivityResult(
        contract = androidx.activity.result.contract.ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            // insert image markdown
            val currentText = contentValue.text
            val selection = contentValue.selection
            val min = minOf(selection.start, selection.end)
            val markdownStart = "![Image](${uri})"
            val newText = currentText.substring(0, min) + markdownStart + currentText.substring(maxOf(selection.start, selection.end))
            contentValue = contentValue.copy(
                text = newText,
                selection = androidx.compose.ui.text.TextRange(min + markdownStart.length)
            )
        }
    }

    fun insertMarkdown(markdownStart: String, markdownEnd: String) {
        val currentText = contentValue.text
        val selection = contentValue.selection
        if (selection.collapsed) {
            val newText = currentText.substring(0, selection.start) + markdownStart + markdownEnd + currentText.substring(selection.end)
            contentValue = contentValue.copy(
                text = newText,
                selection = androidx.compose.ui.text.TextRange(selection.start + markdownStart.length)
            )
        } else {
            val min = minOf(selection.start, selection.end)
            val max = maxOf(selection.start, selection.end)
            val unselectedStart = currentText.substring(0, min)
            val selectedText = currentText.substring(min, max)
            val unselectedEnd = currentText.substring(max)
            val newText = unselectedStart + markdownStart + selectedText + markdownEnd + unselectedEnd
            contentValue = contentValue.copy(
                text = newText,
                selection = androidx.compose.ui.text.TextRange(unselectedStart.length, unselectedStart.length + markdownStart.length + selectedText.length + markdownEnd.length)
            )
        }
    }

    fun insertLinePrefix(prefix: String) {
        val currentText = contentValue.text
        val selection = contentValue.selection
        val min = minOf(selection.start, selection.end)
        var lineStart = currentText.lastIndexOf('\n', min - 1)
        if (lineStart == -1) lineStart = 0 else lineStart += 1
        
        val newText = currentText.substring(0, lineStart) + prefix + currentText.substring(lineStart)
        val offset = prefix.length
        contentValue = contentValue.copy(
            text = newText,
            selection = androidx.compose.ui.text.TextRange(selection.start + offset, selection.end + offset)
        )
    }

    Box(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        Column(modifier = Modifier.fillMaxSize()) {
            // ── Top Bar ───────────────────────────────────────
            CuratorTopBar(
                title = "The Curator",
                onBack = onBack,
                onSave = { onSave(title, contentValue.text) },
                onDelete = if (mode == "edit") onDelete else null
            )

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
                BasicNoBorderTextFieldValue(
                    value = contentValue,
                    onValueChange = { contentValue = it },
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
                    ToolbarIconButton(icon = Icons.Default.FormatBold,          label = "Bold", onClick = { insertMarkdown("**", "**") })
                    ToolbarIconButton(icon = Icons.Default.FormatItalic,        label = "Italic", onClick = { insertMarkdown("*", "*") })
                    ToolbarIconButton(icon = Icons.AutoMirrored.Filled.FormatListBulleted,  label = "List", onClick = { insertLinePrefix("- ") })
                    ToolbarIconButton(icon = Icons.Default.Checklist,           label = "Checklist", onClick = { insertLinePrefix("- [ ] ") })
                    Box(modifier = Modifier.width(1.dp).height(24.dp).background(ColorOnSurfaceVar().copy(0.3f)))
                    ToolbarIconButton(icon = Icons.Default.Link,                label = "Link", onClick = { 
                        val selection = contentValue.selection
                        linkText = contentValue.text.substring(minOf(selection.start, selection.end), maxOf(selection.start, selection.end))
                        showLinkDialog = true 
                    })
                    ToolbarIconButton(icon = Icons.Default.PhotoCamera,         label = "Camera", onClick = { imagePickerLauncher.launch("image/*") })
                }
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Brush.linearGradient(listOf(ColorPrimary(), ColorPrimaryLight())))
                        .clickable { onSave(title, contentValue.text) }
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

    if (showLinkDialog) {
        AlertDialog(
            onDismissRequest = { showLinkDialog = false },
            title = { Text("Insert Link", fontWeight = FontWeight.Bold) },
            text = {
                Column {
                    OutlinedTextField(
                        value = linkText,
                        onValueChange = { linkText = it },
                        label = { Text("Text to display") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = linkUrl,
                        onValueChange = { linkUrl = it },
                        label = { Text("URL") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    insertMarkdown("[$linkText](", "$linkUrl)")
                    showLinkDialog = false
                }) { Text("Insert", fontWeight = FontWeight.Bold, color = ColorPrimary()) }
            },
            dismissButton = {
                TextButton(onClick = { showLinkDialog = false }) { Text("Cancel", color = ColorOnSurfaceVar()) }
            },
            containerColor = ColorSurface(),
            shape = RoundedCornerShape(28.dp)
        )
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
private fun ToolbarIconButton(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, onClick: () -> Unit = {}) {
    IconButton(onClick = onClick, modifier = Modifier.size(40.dp)) {
        Icon(imageVector = icon, contentDescription = label, tint = ColorOnSurfaceVar(), modifier = Modifier.size(20.dp))
    }
}

class MarkdownVisualTransformation(private val colorPrimary: Color, private val colorOnSurface: Color) : androidx.compose.ui.text.input.VisualTransformation {
    override fun filter(text: androidx.compose.ui.text.AnnotatedString): androidx.compose.ui.text.input.TransformedText {
        val originalText = text.text
        val mapping = mutableListOf<Int>()
        
        // Custom parsing to build mapping alongside actual text
        var outText = ""
        var i = 0
        val builder = androidx.compose.ui.text.AnnotatedString.Builder()

        while (i < originalText.length) {
            if (originalText.startsWith("- [ ] ", i)) {
                val replacement = "☐ "
                val startLen = outText.length
                outText += replacement
                for (k in replacement.indices) mapping.add(i)
                builder.addStyle(androidx.compose.ui.text.SpanStyle(color = colorPrimary), startLen, outText.length)
                i += 6
                continue
            }
            if (originalText.startsWith("- [x] ", i) || originalText.startsWith("- [X] ", i)) {
                val replacement = "☑ "
                val startLen = outText.length
                outText += replacement
                for (k in replacement.indices) mapping.add(i)
                builder.addStyle(androidx.compose.ui.text.SpanStyle(color = colorPrimary), startLen, outText.length)
                i += 6
                continue
            }
            if (originalText.startsWith("- ", i)) {
                val replacement = "• "
                val startLen = outText.length
                outText += replacement
                for (k in replacement.indices) mapping.add(i + k)
                builder.addStyle(androidx.compose.ui.text.SpanStyle(fontWeight = androidx.compose.ui.text.font.FontWeight.Bold), startLen, outText.length)
                i += 2
                continue
            }
            if (originalText.startsWith("![", i)) {
                val altEnd = originalText.indexOf("](", i)
                if (altEnd != -1) {
                    val urlEnd = originalText.indexOf(")", altEnd)
                    if (urlEnd != -1) {
                        val alt = originalText.substring(i + 2, altEnd)
                        val replacement = "🖼️ " + (if (alt.isEmpty()) "Image" else alt)
                        val startLen = outText.length
                        outText += replacement
                        for (k in replacement.indices) mapping.add(i)
                        builder.addStyle(androidx.compose.ui.text.SpanStyle(color = colorPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold), startLen, outText.length)
                        i = urlEnd + 1
                        continue
                    }
                }
            }
            if (originalText.startsWith("[", i)) {
                val altEnd = originalText.indexOf("](", i)
                if (altEnd != -1) {
                    val urlEnd = originalText.indexOf(")", altEnd)
                    if (urlEnd != -1) {
                        val alt = originalText.substring(i + 1, altEnd)
                        val startLen = outText.length
                        outText += alt
                        for (k in alt.indices) mapping.add(i + 1 + k)
                        builder.addStyle(androidx.compose.ui.text.SpanStyle(color = colorPrimary, textDecoration = androidx.compose.ui.text.style.TextDecoration.Underline), startLen, outText.length)
                        i = urlEnd + 1
                        continue
                    }
                }
            }
            if (originalText.startsWith("**", i)) {
                val end = originalText.indexOf("**", i + 2)
                if (end != -1) {
                    val content = originalText.substring(i + 2, end)
                    val startLen = outText.length
                    outText += content
                    for (k in content.indices) mapping.add(i + 2 + k)
                    builder.addStyle(androidx.compose.ui.text.SpanStyle(fontWeight = androidx.compose.ui.text.font.FontWeight.Bold), startLen, outText.length)
                    i = end + 2
                    continue
                }
            }
            if (originalText.startsWith("*", i)) {
                val end = originalText.indexOf("*", i + 1)
                if (end != -1) {
                    val content = originalText.substring(i + 1, end)
                    val startLen = outText.length
                    outText += content
                    for (k in content.indices) mapping.add(i + 1 + k)
                    builder.addStyle(androidx.compose.ui.text.SpanStyle(fontStyle = androidx.compose.ui.text.font.FontStyle.Italic), startLen, outText.length)
                    i = end + 1
                    continue
                }
            }
            outText += originalText[i]
            mapping.add(i)
            i++
        }
        mapping.add(originalText.length)

        val finalAnnotated = androidx.compose.ui.text.buildAnnotatedString {
            append(outText)
            val styles = builder.toAnnotatedString().spanStyles
            for (style in styles) {
                addStyle(style.item, style.start, style.end)
            }
        }

        val offsetMapping = object : androidx.compose.ui.text.input.OffsetMapping {
            override fun originalToTransformed(offset: Int): Int {
                var transformedOffset = 0
                for (j in 0 until minOf(offset, originalText.length)) {
                    if (mapping.contains(j)) {
                        transformedOffset++
                    }
                }
                return transformedOffset
            }
            override fun transformedToOriginal(offset: Int): Int {
                if (offset >= mapping.size) return originalText.length
                return mapping[offset]
            }
        }
        return androidx.compose.ui.text.input.TransformedText(finalAnnotated, offsetMapping)
    }
}

fun parseMarkdown(text: String, colorPrimary: Color, colorOnSurface: Color): androidx.compose.ui.text.AnnotatedString {
    val builder = androidx.compose.ui.text.AnnotatedString.Builder()
    var i = 0
    while (i < text.length) {
        if (text.startsWith("- [ ] ", i)) {
            val start = builder.length
            builder.append("☐ ")
            builder.addStyle(androidx.compose.ui.text.SpanStyle(color = colorPrimary), start, builder.length)
            i += 6
            continue
        }
        if (text.startsWith("- [x] ", i) || text.startsWith("- [X] ", i)) {
            val start = builder.length
            builder.append("☑ ")
            builder.addStyle(androidx.compose.ui.text.SpanStyle(color = colorPrimary), start, builder.length)
            i += 6
            continue
        }
        if (text.startsWith("- ", i)) {
            val start = builder.length
            builder.append("• ")
            builder.addStyle(androidx.compose.ui.text.SpanStyle(fontWeight = androidx.compose.ui.text.font.FontWeight.Bold), start, builder.length)
            i += 2
            continue
        }
        if (text.startsWith("![", i)) {
            val altEnd = text.indexOf("](", i)
            if (altEnd != -1) {
                val urlEnd = text.indexOf(")", altEnd)
                if (urlEnd != -1) {
                    val alt = text.substring(i + 2, altEnd)
                    val start = builder.length
                    builder.append("🖼️ " + (if (alt.isEmpty()) "Image" else alt))
                    builder.addStyle(androidx.compose.ui.text.SpanStyle(color = colorPrimary, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold), start, builder.length)
                    i = urlEnd + 1
                    continue
                }
            }
        }
        if (text.startsWith("[", i)) {
            val altEnd = text.indexOf("](", i)
            if (altEnd != -1) {
                val urlEnd = text.indexOf(")", altEnd)
                if (urlEnd != -1) {
                    val alt = text.substring(i + 1, altEnd)
                    val start = builder.length
                    builder.append(alt)
                    builder.addStyle(androidx.compose.ui.text.SpanStyle(color = colorPrimary, textDecoration = androidx.compose.ui.text.style.TextDecoration.Underline), start, builder.length)
                    i = urlEnd + 1
                    continue
                }
            }
        }
        if (text.startsWith("**", i)) {
            val end = text.indexOf("**", i + 2)
            if (end != -1) {
                val content = text.substring(i + 2, end)
                val start = builder.length
                builder.append(content)
                builder.addStyle(androidx.compose.ui.text.SpanStyle(fontWeight = androidx.compose.ui.text.font.FontWeight.Bold), start, builder.length)
                i = end + 2
                continue
            }
        }
        if (text.startsWith("*", i)) {
            val end = text.indexOf("*", i + 1)
            if (end != -1) {
                val content = text.substring(i + 1, end)
                val start = builder.length
                builder.append(content)
                builder.addStyle(androidx.compose.ui.text.SpanStyle(fontStyle = androidx.compose.ui.text.font.FontStyle.Italic), start, builder.length)
                i = end + 1
                continue
            }
        }
        builder.append(text[i])
        i++
    }
    return builder.toAnnotatedString()
}

@Composable
private fun BasicNoBorderTextFieldValue(
    value: androidx.compose.ui.text.input.TextFieldValue,
    onValueChange: (androidx.compose.ui.text.input.TextFieldValue) -> Unit,
    placeholder: String,
    textStyle: androidx.compose.ui.text.TextStyle,
    minLines: Int = 1
) {
    val primaryColor = ColorPrimary()
    val onSurfaceColor = ColorOnSurface()
    val visualTransformation = remember(primaryColor, onSurfaceColor) { MarkdownVisualTransformation(primaryColor, onSurfaceColor) }

    androidx.compose.foundation.text.BasicTextField(
        value = value,
        onValueChange = onValueChange,
        textStyle = textStyle.copy(color = ColorOnSurface()),
        modifier = Modifier.fillMaxWidth(),
        minLines = minLines,
        visualTransformation = visualTransformation,
        decorationBox = { inner ->
            if (value.text.isEmpty()) {
                Text(text = placeholder, style = textStyle.copy(color = ColorOnSurfaceVar().copy(0.6f)))
            }
            inner()
        }
    )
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
    Box(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        Column(modifier = Modifier.fillMaxSize()) {
            // ── Top Bar ───────────────────────────────────────
            CuratorTopBar(title = "Settings")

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
                            Text("Edit\nProfile", color = ColorPrimary(), fontWeight = FontWeight.SemiBold, fontSize = 13.sp, textAlign = TextAlign.Center)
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
                    border = androidx.compose.foundation.BorderStroke(1.dp, ColorError().copy(0.4f)),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = ColorError())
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
        color = ColorOnSurface(),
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
