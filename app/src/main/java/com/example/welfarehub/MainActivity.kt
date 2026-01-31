package com.example.welfarehub

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.speech.RecognizerIntent
import android.speech.tts.TextToSpeech
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.welfareassist.data.SchemeData
import com.example.welfareassist.logic.EligibilityLogic
import com.example.welfareassist.logic.checkScam
import com.example.welfareassist.logic.detectScheme
import com.example.welfareassist.model.User
import java.util.*

class MainActivity : ComponentActivity(), TextToSpeech.OnInitListener {

    private lateinit var tts: TextToSpeech

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        tts = TextToSpeech(this, this)

        setContent {
            MaterialTheme {
                WelfareApp { speak(it) }
            }
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            tts.language = Locale.getDefault()
        }
    }

    private fun speak(text: String) {
        tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
    }

    override fun onDestroy() {
        tts.shutdown()
        super.onDestroy()
    }
}

@Composable
fun WelfareApp(speakOut: (String) -> Unit) {

    var age by remember { mutableStateOf("") }
    var income by remember { mutableStateOf("") }
    var query by remember { mutableStateOf("") }
    var scamText by remember { mutableStateOf("") }
    var output by remember { mutableStateOf("") }

    val voiceLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val text =
                result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            if (!text.isNullOrEmpty()) {
                query = text[0]
            }
        }
    }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize()
    ) {

        Text(
            text = "Welfare Assist",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = age,
            onValueChange = { age = it },
            label = { Text("Age") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = income,
            onValueChange = { income = it },
            label = { Text("Annual Income") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            label = { Text("Ask in local language (text or voice)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row {
            Button(onClick = {
                val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
                intent.putExtra(
                    RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                    RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
                )
                intent.putExtra(
                    RecognizerIntent.EXTRA_LANGUAGE,
                    Locale.getDefault()
                )
                voiceLauncher.launch(intent)
            }) {
                Text("🎤 Speak")
            }

            Spacer(modifier = Modifier.width(12.dp))

            Button(onClick = {

                val schemeName = detectScheme(query)

                if (schemeName == null) {
                    output = "No matching welfare scheme found."
                } else {
                    val scheme =
                        SchemeData.schemes.first { it.name == schemeName }

                    val user = User(
                        age = age.toIntOrNull() ?: 0,
                        income = income.toIntOrNull() ?: 0,
                        state = "AP"
                    )

                    val result =
                        EligibilityLogic.checkEligibility(user, scheme)

                    output = if (result.first) {
                        "Eligible for ${scheme.name}. ${scheme.description}"
                    } else {
                        "Not eligible: ${result.second}"
                    }
                }

                speakOut(output)

            }) {
                Text("Check Welfare")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = scamText,
            onValueChange = { scamText = it },
            label = { Text("Paste suspicious message") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = {
            output = checkScam(scamText)
            speakOut(output)
        }) {
            Text("Check Scam")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = output)
    }
}