package br.me.vitorcsouza.imobiliaria.presentation.components


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.me.vitorcsouza.imobiliaria.R

@Composable
fun MetaChip(icon: Int, text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = icon),
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            colorFilter = ColorFilter.tint(colorResource(id = R.color.grey))
        )

        Spacer(modifier = Modifier.size(8.dp))

        Text(
            text = text,
            color = colorResource(id = R.color.grey),
            fontSize = 10.sp,
        )
    }
}

@Preview
@Composable
fun MetaChipPreview() {
    MetaChip(
        icon = R.drawable.bed,
        text = "Meta Chip"
    )
}
