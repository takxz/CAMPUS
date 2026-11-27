package fr.esgi.campus.ui.theme

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewFontScale
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import fr.esgi.campus.R
import fr.esgi.campus.data.Event


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventListScreen(events: List<Event>) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text(stringResource(R.string.app_name)) })
        }
    ) { innerPadding ->
        LazyColumn(contentPadding = innerPadding, verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(listEventTest){
                EventCard(
                    it,
                    onClick = {
                        Log.d(tagEventList, "Event opened : ${it.id}")
                    },
                    onBook = {
                        Log.d(tagEventList, "Event booked : ${it.id}")
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Preview
@PreviewLightDark
@PreviewFontScale
@PreviewScreenSizes
@Composable
fun EventListScreenPreview(){
    EventListScreen(listEventTest)
}

val tagEventList = "CAMPUS"

val listEventTest = mutableListOf(
    Event(1, "Soirée au Bar", "Soirée", null, 50),
    Event(2, "Conférence IA", "Networking", "Amphi 101", 0),
    Event(3, "Afterwork", "Soirée", "Bar Nova", 15),
    Event(4, "Pique-nique", "Evenement", "Parc Barbieux", 30),
    Event(5, "Petit-dej", "Networking", "Au bureau", 10),
    Event(6, "Hackathon", "Networking", "Salle 204", 60),
    Event(7, "Tournoi de foot", "Evenement", "Stade Pierre Mauroy", 40),
    Event(8, "Soirée d'intégration", "Soirée", "Le Spot", 200),
    Event(9, "Atelier CV", "Networking", null, 25),
    Event(10, "Barbecue", "Evenement", "Jardin du campus", 35),
    Event(11, "Karaoké", "Soirée", "Bar Nova", 20),
    Event(12, "Forum entreprises", "Networking", "Hall A", 300),
    Event(13, "Journée sport", "Evenement", "Gymnase", 80),
    Event(14, "Soirée jeux", "Soirée", "Foyer étudiant", 30),
    Event(15, "Masterclass Kotlin", "Networking", "Amphi 102", 90)
)