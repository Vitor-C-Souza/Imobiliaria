package br.me.vitorcsouza.imobiliaria.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.me.vitorcsouza.imobiliaria.R

@Composable
fun CategoriesRow(
    selectedCategory: String? = null,
    onCategorySelected: (String?) -> Unit = {}
) {
    val categories = listOf(
        Triple("Casa", R.drawable.ic_house, R.color.blue),
        Triple("Apartamento", R.drawable.ic_apartment, R.color.red),
        Triple("Vila", R.drawable.ic_villa, R.color.green),
        Triple("Bangalô", R.drawable.ic_bungalow, R.color.orange),
        Triple("Terreno", R.drawable.ic_land, R.color.purple)
    )

    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
        contentPadding = PaddingValues(horizontal = 16.dp),
    ) {
        items(categories) { category ->
            val (title, icon, color) = category
            CategoryItem(
                icon = icon,
                title = title,
                color = color,
                isSelected = title == selectedCategory,
                onClick = {
                    if (selectedCategory == title) {
                        onCategorySelected(null)
                    } else {
                        onCategorySelected(title)
                    }
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CategoriesRowPreview() {
    CategoriesRow(selectedCategory = "Casa")
}
