package br.me.vitorcsouza.imobiliaria.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.me.vitorcsouza.imobiliaria.R

@Composable
fun SearchRow() {
    var query by remember { mutableStateOf("") }

    Row(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TextField(
            value = query,
            onValueChange = { query = it },
            singleLine = true,
            placeholder = {
                Text(
                    text = "Pesquisar",
                    color = Color.Gray
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search Icon",
                    tint = colorResource(R.color.grey),
                    modifier = Modifier.size(18.dp)
                )
            },
            modifier = Modifier
                .weight(1f)
                .height(52.dp)
                .border(1.dp, colorResource(R.color.grey), shape = RoundedCornerShape(30.dp))
                .clip(RoundedCornerShape(30.dp)),

            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = colorResource(R.color.lightgrey),
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent,
                cursorColor = colorResource(R.color.black)
            )
        )
        Spacer(modifier = Modifier.size(16.dp))

        Box(
            modifier = Modifier
                .size(size = 45.dp)
                .clip(shape = RoundedCornerShape(size = 50.dp))
                .background(color = colorResource(id = R.color.blue)),
            contentAlignment = Alignment.Center
        ) {

            Icon(
                imageVector = Icons.Default.Settings,
                contentDescription = "Configurations",
                tint = Color.White,
                modifier = Modifier.size(20.dp)
            )

        }

    }
}

@Preview
@Composable
fun SearchRowPreview() {
    SearchRow()
}