package com.example.superheroes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.superheroes.ui.theme.SuperheroesTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SuperheroesTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = colorScheme.background
                ) {
                    SuperheroesApp()
                }
            }
        }
    }
}

    /**
     * Función componible que representa la aplicación completa, incluyendo el Scaffold
     * y la barra superior de la app.
     */

    @Composable
    fun SuperheroesApp() {
        Scaffold(
            topBar = {
                SuperheroesTopAppBar()
            },
            containerColor = colorScheme.background
        ) { paddingValues ->
            HeroesScreen(modifier = Modifier.padding(paddingValues))
        }
    }

    /**
     * Función componible que muestra la barra superior (TopAppBar) de la app.
     */
    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun SuperheroesTopAppBar(modifier: Modifier = Modifier) {
        CenterAlignedTopAppBar(
            title = {
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.displayLarge,
                )
            },
            colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                containerColor = colorScheme.background,
                titleContentColor = colorScheme.onSurface
            ),
            modifier = modifier
        )
    }
// ---------------------------------------------------------------------
// Previsualizaciones (Asume R.string.app_name existe)
// ---------------------------------------------------------------------
@Preview(showBackground = true)
@Composable
fun SuperheroesPreview(){
    SuperheroesTheme {
        SuperheroesApp()
    }
}