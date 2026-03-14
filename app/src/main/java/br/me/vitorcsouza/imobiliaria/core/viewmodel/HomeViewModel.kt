package br.me.vitorcsouza.imobiliaria.core.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import br.me.vitorcsouza.imobiliaria.core.model.Property
import br.me.vitorcsouza.imobiliaria.core.model.sampleProperties

class HomeViewModel: ViewModel() {

    val properties = mutableStateListOf<Property>()

    init {
        properties.addAll(sampleProperties())
    }
}