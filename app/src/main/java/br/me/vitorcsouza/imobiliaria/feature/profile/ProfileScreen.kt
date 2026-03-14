package br.me.vitorcsouza.imobiliaria.feature.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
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
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import br.me.vitorcsouza.imobiliaria.R
import br.me.vitorcsouza.imobiliaria.core.viewmodel.ProfileViewModel
import br.me.vitorcsouza.imobiliaria.presentation.components.OptionRow
import br.me.vitorcsouza.imobiliaria.presentation.components.TopBar

@Composable
fun ProfileScreen(
    navController: NavController,
    profileViewModel: ProfileViewModel = viewModel(),
) {
    val user = profileViewModel.userProfile.value

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.lightgrey)),
        contentPadding = PaddingValues(bottom = 100.dp),
    ) {
        item { TopBar(onBack = { navController.navigateUp() }) }
        item { Spacer(Modifier.height(height = 16.dp)) }
        item {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.profile),
                    contentDescription = "Profile Image",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(100.dp)
                        .clip(shape = CircleShape)
                )
            }
        }
        item { Spacer(Modifier.height(height = 16.dp)) }
        item {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = user.name,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorResource(id = R.color.black)
                )
                Spacer(Modifier.height(height = 8.dp))
                Text(
                    text = user.phone,
                    fontSize = 16.sp,
                    color = colorResource(id = R.color.grey),
                )
            }
        }
        item { Spacer(Modifier.height(height = 24.dp)) }
        item { OptionRow(title = "Informações da Conta") }
        item { OptionRow(title = "Seguranca") }
        item { OptionRow(title = "Pagamentos") }
        item { OptionRow(title = "Notificações") }
        item { OptionRow(title = "Idioma") }
        item { OptionRow(title = "Tema") }
        item { OptionRow(title = "Politica de Privacidade") }
        item { Spacer(Modifier.height(8.dp)) }
    }
}

@Preview(showBackground = true)
@Composable
private fun ProfileScreenPreview() {
    val navController = rememberNavController()
    ProfileScreen(navController = navController)
}
