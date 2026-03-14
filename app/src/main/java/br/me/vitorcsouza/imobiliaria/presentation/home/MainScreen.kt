package br.me.vitorcsouza.imobiliaria.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import br.me.vitorcsouza.imobiliaria.R
import br.me.vitorcsouza.imobiliaria.core.viewmodel.HomeViewModel
import br.me.vitorcsouza.imobiliaria.presentation.components.CategoriesRow
import br.me.vitorcsouza.imobiliaria.presentation.components.HeaderSection
import br.me.vitorcsouza.imobiliaria.presentation.components.PropertyCard
import br.me.vitorcsouza.imobiliaria.presentation.components.SearchRow
import java.text.Normalizer

@Composable
fun MainScreen(homeViewModel: HomeViewModel = viewModel()) {
    // 1. Mudamos o estado para String opcional (null significa nenhum filtro)
    var selectedCategory by remember { mutableStateOf<String?>(null) }

    fun String.normalize(): String {
        return Normalizer.normalize(this, Normalizer.Form.NFD)
            .replace("\\p{InCombiningDiacriticalMarks}+".toRegex(), "")
            .lowercase()
    }

    val filteredItems = remember(selectedCategory, homeViewModel.properties) {
        // 2. Se for null, retorna todos os itens
        if (selectedCategory == null) {
            homeViewModel.properties
        } else {
            val categoryNormalized = selectedCategory!!.normalize()
            homeViewModel.properties.filter { property ->
                property.type.normalize().contains(categoryNormalized)
            }
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .background(colorResource(R.color.lightgrey)),
        contentPadding = PaddingValues(bottom = 100.dp),
    ) {
        item { HeaderSection() }
        item { Spacer(Modifier.height(16.dp)) }
        item { SearchRow() }
        item { Spacer(Modifier.height(16.dp)) }
        item { 
            CategoriesRow(
                selectedCategory = selectedCategory,
                onCategorySelected = { category ->
                    // 3. Atualiza o estado (pode ser String ou null)
                    selectedCategory = category
                }
            ) 
        }
        item { Spacer(Modifier.height(8.dp)) }
        items(filteredItems) { property -> PropertyCard(property) }
        item { Spacer(Modifier.height(16.dp)) }
    }
}

@Preview
@Composable
private fun MainScreenPreview() {
    MainScreen()
}
