package io.github.pawellazarew.masterskaya

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val catalog = runCatching { loadCatalog(assets) }.getOrNull()
        val preferences = getSharedPreferences("masterskaya", Context.MODE_PRIVATE)

        setContent {
            StudioTheme {
                var saved by rememberSaveable {
                    mutableStateOf(preferences.getStringSet("savedPieces", emptySet()).orEmpty().sorted().joinToString(","))
                }
                val ids = saved.split(',').filter(String::isNotEmpty).toSet()
                Studio(catalog, ids) { id ->
                    val updated = if (id in ids) ids - id else ids + id
                    preferences.edit().putStringSet("savedPieces", updated).apply()
                    saved = updated.sorted().joinToString(",")
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun Studio(catalog: List<Piece>?, saved: Set<String>, toggle: (String) -> Unit) {
    var category by rememberSaveable { mutableStateOf(Category.All) }
    var showingSaved by rememberSaveable { mutableStateOf(false) }
    var pieceId by rememberSaveable { mutableStateOf<String?>(null) }
    val grid = rememberLazyGridState()
    val savedGrid = rememberLazyGridState()
    val piece = catalog?.firstOrNull { it.id == pieceId }

    fun goBack() {
        if (pieceId != null) pieceId = null else showingSaved = false
    }

    BackHandler(enabled = pieceId != null || showingSaved, onBack = ::goBack)

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background),
                title = {
                    when {
                        piece != null -> Unit
                        showingSaved -> Text("Избранное", Modifier.semantics { heading() })
                        else -> Text(
                            "Мастерская",
                            modifier = Modifier.semantics { heading() },
                            style = MaterialTheme.typography.headlineLarge,
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                },
                navigationIcon = {
                    if (showingSaved || piece != null) {
                        IconButton(onClick = ::goBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
                        }
                    }
                },
                actions = {
                    if (!showingSaved && piece == null) {
                        IconButton(onClick = { showingSaved = true }) {
                            Icon(
                                if (saved.isEmpty()) Icons.Filled.FavoriteBorder else Icons.Filled.Favorite,
                                contentDescription = "Избранное",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            )
        }
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            when {
                catalog == null -> Text("Каталог недоступен", Modifier.align(Alignment.Center))
                piece != null -> PieceDetail(piece, piece.id in saved) { toggle(piece.id) }
                showingSaved -> {
                    val items = catalog.filter { it.id in saved }
                    if (items.isEmpty()) {
                        SavedEmpty(onReturn = { showingSaved = false })
                    } else {
                        PieceGrid(items, saved, savedGrid, onOpen = { pieceId = it }, toggle = toggle)
                    }
                }
                else -> PieceGrid(
                    pieces = catalog.filter { category == Category.All || it.category == category.key },
                    saved = saved,
                    state = grid,
                    onOpen = { pieceId = it },
                    toggle = toggle,
                    category = category,
                    onCategoryChange = { category = it }
                )
            }
        }
    }
}
