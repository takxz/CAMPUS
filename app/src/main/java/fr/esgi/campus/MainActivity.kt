package fr.esgi.campus

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import fr.esgi.campus.ui.theme.CampusTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tag = "CAMPUS"

        val capacity = "douze".toIntOrNull() ?: 0

        Log.d(tag, "Places: $capacity")

        //Erreur 1 --> au build: Initializer type mismatch: expected 'Int', actual 'String'
        //Erreur 2  Fatal exception :   1 -->java.lang.RuntimeException: Unable to start activity ComponentInfo{fr.esgi.campus/fr.esgi.campus.MainActivity}: java.lang.NumberFormatException: For input string: "douze"
        //                              2 -->Caused by: java.lang.NumberFormatException: For input string: "douze"


        enableEdgeToEdge()
        setContent {
            CampusTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }

    @Composable
    fun Greeting(name: String, modifier: Modifier = Modifier) {
        Text(
            text = "Hello $name!",
            modifier = modifier
        )
    }

    @Preview(showBackground = true)
    @Composable
    fun GreetingPreview() {
        CampusTheme {
            Greeting("Android")
        }
    }
}