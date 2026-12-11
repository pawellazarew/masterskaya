package io.github.pawellazarew.masterskaya

import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import java.io.IOException

@Composable
fun PieceGrid(
    pieces: List<Piece>,
    saved: Set<String>,
    state: LazyGridState,
    onOpen: (String) -> Unit,
    toggle: (String) -> Unit,
    category: Category? = null,
    onCategoryChange: (Category) -> Unit = {}
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(if (LocalDensity.current.fontScale >= 1.5f) 1 else 2),
        state = state,
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        if (category != null) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Photo("studio", ratio = 2.2f)
                    Row(
                        Modifier.horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Category.entries.forEach { option ->
                            FilterChip(
                                selected = option == category,
                                onClick = { onCategoryChange(option) },
                                label = { Text(option.label) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                                    selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                leadingIcon = if (option == category) {
                                    { Icon(Icons.Filled.Check, contentDescription = null) }
                                } else null
                            )
                        }
                    }
                    HorizontalDivider()
                }
            }
        }

        items(pieces, key = { it.id }) { piece ->
            val selected = piece.id in saved
            Box {
                Column(
                    Modifier.clickable(onClick = { onOpen(piece.id) }).padding(bottom = 4.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Photo(piece.id, ratio = 1f)
                    Text(piece.name, style = MaterialTheme.typography.titleSmall, modifier = Modifier.padding(top = 3.dp))
                    Text(piece.formattedPrice(), color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                IconButton(
                    onClick = { toggle(piece.id) },
                    modifier = Modifier.align(Alignment.TopEnd).padding(2.dp)
                ) {
                    Box(
                        Modifier.background(MaterialTheme.colorScheme.surface, CircleShape).padding(7.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            if (selected) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                            contentDescription = if (selected) "Убрать из избранного: ${piece.name}" else "В избранное: ${piece.name}",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PieceDetail(piece: Piece, saved: Boolean, toggle: () -> Unit) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(start = 20.dp, end = 20.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Photo(piece.id, ratio = 1f)
        Text(
            piece.name,
            modifier = Modifier.semantics { heading() },
            style = MaterialTheme.typography.headlineLarge,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.SemiBold
        )
        Text(piece.formattedPrice(), style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
        Text(piece.description, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
        HorizontalDivider()
        Text("Размер · ${piece.size}")
        Text("Покрытие · ${piece.finish}")
        Button(onClick = toggle, modifier = Modifier.fillMaxWidth().heightIn(min = 50.dp)) {
            Text(if (saved) "Убрать из избранного" else "В избранное", textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun SavedEmpty(onReturn: () -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(18.dp, Alignment.CenterVertically)
    ) {
        Icon(Icons.Filled.FavoriteBorder, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        Text("Вы ещё ничего не сохранили", style = MaterialTheme.typography.titleLarge, textAlign = TextAlign.Center)
        Button(onClick = onReturn) { Text("Открыть каталог") }
    }
}

@Composable
private fun Photo(id: String, ratio: Float) {
    val assets = LocalContext.current.assets
    val photo = remember(assets, id) {
        try {
            assets.open("assets/$id.jpg").use { BitmapFactory.decodeStream(it)?.asImageBitmap() }
        } catch (_: IOException) {
            null
        }
    }
    val frame = Modifier.fillMaxWidth().aspectRatio(ratio).clip(RoundedCornerShape(10.dp))
    if (photo != null) {
        Image(photo, contentDescription = null, modifier = frame, contentScale = ContentScale.Crop)
    } else {
        Box(frame.background(MaterialTheme.colorScheme.outlineVariant))
    }
}
