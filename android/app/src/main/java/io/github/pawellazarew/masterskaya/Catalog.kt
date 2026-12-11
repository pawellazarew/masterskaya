package io.github.pawellazarew.masterskaya

import android.content.res.AssetManager
import org.json.JSONArray
import java.text.NumberFormat
import java.util.Locale

enum class Category(val key: String, val label: String) {
    All("", "Все"),
    Mugs("mugs", "Кружки"),
    Bowls("bowls", "Миски"),
    Vases("vases", "Вазы")
}

data class Piece(
    val id: String,
    val category: String,
    val name: String,
    val price: Int,
    val description: String,
    val size: String,
    val finish: String
) {
    fun formattedPrice(): String = NumberFormat.getIntegerInstance(Locale.forLanguageTag("ru-RU"))
        .format(price) + " ₽"
}

fun loadCatalog(assets: AssetManager): List<Piece> {
    val json = assets.open("catalog.json").bufferedReader().use { JSONArray(it.readText()) }
    return List(json.length()) { index ->
        val item = json.getJSONObject(index)
        Piece(
            id = item.getString("id"),
            category = item.getString("category"),
            name = item.getString("name"),
            price = item.getInt("price"),
            description = item.getString("description"),
            size = item.getString("size"),
            finish = item.getString("finish")
        )
    }
}
