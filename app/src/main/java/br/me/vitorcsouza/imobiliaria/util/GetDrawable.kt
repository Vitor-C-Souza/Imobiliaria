package br.me.vitorcsouza.imobiliaria.util

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext

@SuppressLint("DiscouragedApi")
@Composable
fun GetDrawable(name: String): Int {
    val context = LocalContext.current

    return remember (name){
        context.resources.getIdentifier(name, "drawable", context.packageName)
    }
}


