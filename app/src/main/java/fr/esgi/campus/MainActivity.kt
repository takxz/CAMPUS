package fr.esgi.campus

import android.os.Bundle
import android.util.Log
import android.widget.Toast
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
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import fr.esgi.campus.data.Event
import fr.esgi.campus.ui.theme.CampusTheme
import fr.esgi.campus.ui.theme.EventCard
import fr.esgi.campus.ui.theme.EventListScreen

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tag = "CAMPUS"

        val capacity = "douze".toIntOrNull() ?: 0

        Log.d(tag, "Places: $capacity")

        //Erreur 1 --> au build: Initializer type mismatch: expected 'Int', actual 'String'
        //Erreur 2  Fatal exception :   1 -->java.lang.RuntimeException: Unable to start activity ComponentInfo{fr.esgi.campus/fr.esgi.campus.MainActivity}: java.lang.NumberFormatException: For input string: "douze"
        //                              2 -->Caused by: java.lang.NumberFormatException: For input string: "douze"

        val listEvent = mutableListOf(
            Event(1, "Soirée au Bar", "Soirée", null, 50, "Soirée détente entre étudiants autour d'un verre"),
            Event(2, "Conférence IA", "Networking", "Amphi 101", 0, "Conférence sur l'intelligence artificielle et ses usages"),
            Event(3, "Afterwork", "Soirée", "Bar Nova", 15, "Afterwork pour se retrouver après les cours"),
            Event(4, "Pique-nique", "Evenement", "Parc Barbieux", 30, "Pique-nique au parc, chacun apporte à manger"),
            Event(5, "Petit-dej", "Networking", "Au bureau", 10, "Petit-déjeuner pour échanger avec des professionnels"),
            Event(6, "Hackathon", "Networking", "Salle 204", 60, "Hackathon de 24h pour développer un projet en équipe"),
            Event(7, "Tournoi de foot", "Evenement", "Stade Pierre Mauroy", 40, "Tournoi de foot inter-promos"),
            Event(8, "Soirée d'intégration", "Soirée", "Le Spot", 200, "Soirée pour accueillir les nouveaux étudiants"),
            Event(9, "Atelier CV", "Networking", null, 25, "Atelier pour améliorer son CV et sa lettre de motivation"),
            Event(10, "Barbecue", "Evenement", "Jardin du campus", 35, "Barbecue convivial dans le jardin du campus"),
            Event(11, "Karaoké", "Soirée", "Bar Nova", 20, "Soirée karaoké, venez chanter entre amis"),
            Event(12, "Forum entreprises", "Networking", "Hall A", 300, "Rencontrez des entreprises qui recrutent"),
            Event(13, "Journée sport", "Evenement", "Gymnase", 80, "Journée d'activités sportives pour tous les niveaux"),
            Event(14, "Soirée jeux", "Soirée", "Foyer étudiant", 30, "Soirée jeux de société et jeux vidéo"),
            Event(15, "Masterclass Kotlin", "Networking", "Amphi 102", 90, "Masterclass pour progresser en développement Kotlin")
        )
        enableEdgeToEdge()
        setContent {
            CampusTheme {
                EventListScreen(listEvent)
            }
        }
    }
}

@Composable
fun EventHeader(title: String, category: String, location: String? = null,
                modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(text = stringResource(R.string.header_event, title))
        Text(text = stringResource(R.string.header_category, category))
        Text(text = stringResource(R.string.header_location, location ?: stringResource(R.string.location_tbd)))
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

