package fr.esgi.campus.ui.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewFontScale
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import fr.esgi.campus.R
import fr.esgi.campus.data.Event

@Composable
fun EventDetailScreen(event: Event, onBook: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Image(
            painter = painterResource(R.drawable.event_banner),
            contentDescription = event.title,
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        )
        Text(event.title, style = MaterialTheme.typography.headlineMedium)
        Text(event.location ?: stringResource(R.string.location_tbd), style = MaterialTheme.typography.titleMedium)
        Text(event.description.ifEmpty { stringResource(R.string.no_description) })
        if (event.capacity == 0) Text(stringResource(R.string.event_full))
        else Text(pluralStringResource(R.plurals.places_count, event.capacity, event.capacity))
        Button(
            onClick = onBook,
            enabled = event.capacity > 0,
            modifier = Modifier.align(Alignment.End)
        ) { Text(stringResource(R.string.book)) }
    }
}

@Preview(showBackground = true)
@PreviewLightDark
@PreviewFontScale
@PreviewScreenSizes
@Composable
private fun EventDetailScreenPreview() {
    CampusTheme {
        EventDetailScreen(
            Event(2, "Conférence IA", "Networking", "Amphi 101", 150, "Conférence sur l'intelligence artificielle"),
            onBook = {}
        )
    }
}
