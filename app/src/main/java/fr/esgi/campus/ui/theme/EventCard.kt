package fr.esgi.campus.ui.theme

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.colorspace.ColorModel
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import fr.esgi.campus.data.Event

val tag = "CAMPUS"

@Composable
fun EventCard(event: Event, onClick: () -> Unit, modifier: Modifier = Modifier){
    Card(onClick = onClick,
        modifier = modifier,
        colors = CardDefaults.cardColors(
        containerColor = Color(0xFFE1BEE7),
        contentColor = Color.Black
    )) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Text(text = event.title, modifier = Modifier.weight(1f))
                Text(event.category)
            }
            Text(event.location ?: "Lieu à confirmer")
            Spacer(modifier = Modifier.height(12.dp))
            TextButton(
                onClick = onClick,
                modifier = Modifier.align(Alignment.End)
            ) { Text("Voir") }
        }
    }
}

@Preview
@Composable
private fun EventCardPreview(){
    CampusTheme {
        EventCard(listEvent[0], onClick = { Log.d(tag, "Event card opened")}, modifier = Modifier.fillMaxWidth())
        EventCard(listEvent[1], onClick = { Log.d(tag, "Event card opened")}, modifier = Modifier.fillMaxWidth())
    }
}

val listEvent = mutableListOf(
    Event(1, "Soirée au Bar", "Soirée", null, 50),
    Event(2, "Conférence IA", "Networking", "Amphi 101", 150),
    Event(3, "Afterwork", "Soirée", "Bar Nova", 15),
    Event(4, "Pique-nique", "Evenement", "Parc Barbieux", 30),
    Event(5, "Petit-dej", "Networking", "Au bureau", 10)
)