package fr.esgi.campus

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import fr.esgi.campus.data.Event
import fr.esgi.campus.ui.theme.CampusTheme
import fr.esgi.campus.ui.theme.EventCard

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tag = "CAMPUS"

        val capacity = "douze".toIntOrNull() ?: 0

        Log.d(tag, "Places: $capacity")

        //Erreur 1 --> au build: Initializer type mismatch: expected 'Int', actual 'String'
        //Erreur 2  Fatal exception :   1 -->java.lang.RuntimeException: Unable to start activity ComponentInfo{fr.esgi.campus/fr.esgi.campus.MainActivity}: java.lang.NumberFormatException: For input string: "douze"
        //                              2 -->Caused by: java.lang.NumberFormatException: For input string: "douze"

        val listEvent = mutableListOf(
            Event(1, "Soirée au Bar", "Soirée", null, 50),
            Event(2, "Conférence IA", "Networking", "Amphi 101", 150),
            Event(3, "Afterwork", "Soirée", "Bar Nova", 15),
            Event(4, "Pique-nique", "Evenement", "Parc Barbieux", 30),
            Event(5, "Petit-dej", "Networking", "Au bureau", 10)
        )
        enableEdgeToEdge()
        setContent {
            CampusTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.verticalScroll(
                        rememberScrollState()
                    )) {
                        listEvent.forEach { event ->
                            EventCard(event, onClick = { Log.d(tag, "Event opened : ${event.id}")}, modifier = Modifier.fillMaxWidth())
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun EventHeader(title: String, category: String, location: String? = null,
                modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(text = "Event : $title")
        Text(text = "Category : $category")
        Text(text = "Location : ${location ?: "Lieu à confirmer"}")
    }
}


@Preview(showBackground = true)
@Composable
private fun EventHeaderPreview() {
    CampusTheme {
        EventHeader(
            title = "Test",
            category = "Dev",
            location = "Paris"
        )
    }
}

