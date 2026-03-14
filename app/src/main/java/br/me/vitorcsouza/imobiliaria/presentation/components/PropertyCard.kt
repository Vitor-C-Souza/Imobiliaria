package br.me.vitorcsouza.imobiliaria.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.me.vitorcsouza.imobiliaria.R
import br.me.vitorcsouza.imobiliaria.core.model.Property
import coil.compose.AsyncImage

@Composable
fun PropertyCard(item: Property) {
    val white = colorResource(id = R.color.white)
    val black = colorResource(id = R.color.black)
    val grey = colorResource(id = R.color.grey)
    val blue = colorResource(id = R.color.blue)


    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .fillMaxWidth()
            .clip(shape = RoundedCornerShape(16.dp))
            .background(color = white)
    ) {
        Box {
            AsyncImage(
                model = item.pickPath,
                contentDescription = "Imagem do imóvel",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(233.dp)
                    .padding(12.dp)
                    .clip(shape = RoundedCornerShape(30.dp)),
                placeholder = painterResource(R.drawable.ic_house),
                error = painterResource(R.drawable.ic_house),
                contentScale = ContentScale.Crop
            )

            Text(
                text = "$${item.price}",
                color = white,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                modifier = Modifier
                    .padding(start = 28.dp, bottom = 28.dp)
                    .align(Alignment.BottomStart)
                    .clip(RoundedCornerShape(50.dp))
                    .background(blue)
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            )
        }

        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(30.dp))
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = item.title,
                color = black,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Text(
                text = item.address,
                color = grey,
                fontSize = 13.sp,
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                MetaChip(icon = R.drawable.bed, text = "${item.bed} Beds")
                MetaChip(icon = R.drawable.bath, text = "${item.bath} Baths")
                MetaChip(icon = R.drawable.garage, text = if (item.isGarage) "Garagem" else "Sem garagem")
                MetaChip(icon = R.drawable.area, text = "${item.size} m2")
            }
        }
    }
}

@Preview
@Composable
fun PropertyCardPreview() {
    val item = Property(
        type = "casa",
        title = "Residencial Boqueirão",
        address = "Santos, SP",
        pickPath = "https://images.unsplash.com/photo-1583608205776-bfd35f0d9f83?auto=format&fit=crop&w=500&q=80",
        price = 2800,
        bed = 3,
        bath = 2,
        size = 120,
        isGarage = false,
        score = 4.8,
        description = "Casa ampla com quintal e excelente iluminação natural, próxima à praia."
    )
    PropertyCard(item = item)
}