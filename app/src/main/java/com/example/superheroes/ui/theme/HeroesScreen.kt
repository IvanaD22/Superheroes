package com.example.superheroes

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.superheroes.model.Hero
import com.example.superheroes.model.HeroesRepository
import com.example.superheroes.ui.theme.SuperheroesTheme

// [Hero Data Class and Repository are assumed to be available or defined elsewhere]

data class Hero(
    @StringRes val nameRes: Int,
    @StringRes val descriptionRes: Int,
    @DrawableRes val imageRes: Int
)

object HeroesRepository {
    val heroes = listOf(
        // Ejemplo de datos (Asume que R.string y R.drawable existen)
        Hero(R.string.hero1, R.string.description1, R.drawable.android_superhero1),
        Hero(R.string.hero2, R.string.description2, R.drawable.android_superhero2),
        Hero(R.string.hero3, R.string.description3, R.drawable.android_superhero3),
        Hero(R.string.hero4, R.string.description4, R.drawable.android_superhero4),
        Hero(R.string.hero5, R.string.description5, R.drawable.android_superhero5),
        Hero(R.string.hero6, R.string.description6, R.drawable.android_superhero6)
    )
}

/**
 * Composable que representa un único elemento de la lista de superhéroes.
 */
@Composable
fun HeroListItem(
    hero: Hero,
    modifier: Modifier = Modifier
) {
    Card(
        // **CORRECCIÓN 1: Aplicar el color de superficie del tema a la tarjeta.**
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .height(85.dp + 16.dp),
        shape = MaterialTheme.shapes.large
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Sección de texto (Nombre y descripción)
            Column(
                modifier = Modifier
                    .weight(1f)
            ) {
                Text(
                    text = stringResource(hero.nameRes),
                    // **CORRECCIÓN 2: Aplicar el color onSurface al texto.**
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.displaySmall
                )
                Text(
                    text = stringResource(hero.descriptionRes),
                    // **CORRECCIÓN 3: Aplicar el color onSurface al texto.**
                    color = MaterialTheme.colorScheme.onSurfaceVariant, // Usar onSurfaceVariant para la descripción
                    style = MaterialTheme.typography.bodyLarge
                )
            }

            Spacer(Modifier.size(16.dp))

            // Diseño Box con imagen con tamaño de 72dp
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(MaterialTheme.shapes.small)
            ) {
                Image(
                    painter = painterResource(hero.imageRes),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

/**
 * Pantalla que contiene una lista desplazable de superhéroes.
 */
@Composable
fun HeroesScreen(
    modifier: Modifier = Modifier
) {
    // LazyColumn hereda el color de fondo del Scaffold, que se estableció en background.
    LazyColumn(modifier = modifier) {
        items(HeroesRepository.heroes) { hero ->
            HeroListItem(hero = hero)
        }
    }
}

// ---------------------------------------------------------------------
// 3. Previsualizaciones
// ---------------------------------------------------------------------

@Preview(showBackground = true)
@Composable
fun HeroListItemPreview() {
    SuperheroesTheme {
        HeroListItem(
            hero = Hero(
                nameRes = R.string.hero1,
                descriptionRes = R.string.description1,
                imageRes = R.drawable.android_superhero1
            )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HeroesScreenPreview() {
    SuperheroesTheme(darkTheme = false) {
        HeroesScreen()
    }
}
