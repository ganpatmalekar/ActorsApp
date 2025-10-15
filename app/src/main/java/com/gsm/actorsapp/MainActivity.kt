package com.gsm.actorsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.gsm.actorsapp.repository.CharacterRepository
import com.gsm.actorsapp.retrofit.Character
import com.gsm.actorsapp.retrofit.RetrofitInstance
import com.gsm.actorsapp.ui.theme.ActorsAppTheme
import com.gsm.actorsapp.viewmodel.CharacterViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ActorsAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val characterApi =
                        RetrofitInstance.provideApi(RetrofitInstance.provideRetrofit())
                    val repository = CharacterRepository(characterApi)
                    val characterViewModel = CharacterViewModel(repository)

                    MainScreen(
                        modifier = Modifier.padding(innerPadding),
                        characterViewModel
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen(modifier: Modifier = Modifier, viewModel: CharacterViewModel) {
    val characters by viewModel.state.collectAsState()

    // Filtering the actors with images
    val nonEmptyList = mutableListOf<Character>()
    characters.forEach {
        if (it.imageString != "") {
            nonEmptyList.add(it)
        }
    }
    ActorsList(modifier = modifier, charactersList = nonEmptyList)
}

@Composable
fun ActorsList(modifier: Modifier, charactersList: List<Character>) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "Harry Potter - Actors List",
            fontSize = 24.sp,
            modifier = modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        LazyVerticalGrid(columns = GridCells.Fixed(2)) {
            items(items = charactersList) { item ->
                CharacterItem(character = item)
            }
        }
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun CharacterItem(character: Character) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        GlideImage(
            model = character.imageString,
            contentDescription = "Character Image",
            modifier = Modifier
                .padding(4.dp)
                .size(width = 140.dp, height = 180.dp)
        )
        Text(text = character.actorName, fontSize = 20.sp)
    }
}