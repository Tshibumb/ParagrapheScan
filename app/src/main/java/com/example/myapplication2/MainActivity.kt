package com.example.myapplication2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication2.ui.theme.MyApplication2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplication2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // Appel unique à notre composable
                    CompteurDeCaracteres(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun CompteurDeCaracteres(modifier: Modifier = Modifier) {
    var texte by remember { mutableStateOf("") }

    // Logique de calcul
    val nombreCaracteres = texte.count { it.isLetter() }
    val nombreMots = texte.split(" ")
        .filter { it.isNotBlank() }
        .size

    // Définition de Modifiers réutilisables
    val champModifier = Modifier
        .fillMaxWidth()
        .padding(8.dp)

    val zoneAffichageModifier = Modifier
        .padding(vertical = 4.dp)

    val boutonModifier = Modifier
        .padding(top = 16.dp)

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        OutlinedTextField(
            value = texte,
            onValueChange = { it -> texte = it },
            label = { Text("Saisir un paragraphe") },
            modifier = champModifier
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Nombre de lettres : $nombreCaracteres", modifier = zoneAffichageModifier)
        Text(text = "Nombre de mots : $nombreMots", modifier = zoneAffichageModifier)

        Button(
            onClick = { texte = "" },
            modifier = boutonModifier
        ) {
            Text("Effacer le texte")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CompteurPreview() {
    MyApplication2Theme {
        CompteurDeCaracteres()
    }
}
