package com.example.githubandroidlib

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import com.example.githubandroidlib.ui.theme.GitHubandroidlibTheme
import com.pdf.pdfwriter.createPdfWithHeaderFooter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GitHubandroidlibTheme {
                val scope = rememberCoroutineScope()
                var generating by remember { mutableStateOf(false) }
                Scaffold(modifier = Modifier.fillMaxSize()) { p ->
                    Column(Modifier.padding(p).fillMaxSize(), Arrangement.Center, Alignment.CenterHorizontally) {
                        if (generating) CircularProgressIndicator(Modifier.semantics { contentDescription = "Generating" })
                        else Button(onClick = {
                            scope.launch {
                                generating = true
                                try {
                                    withContext(Dispatchers.IO) { createPdfWithHeaderFooter(this@MainActivity, "pdfS.pdf") }
                                    Toast.makeText(this@MainActivity, "PDF Generated", Toast.LENGTH_SHORT).show()
                                } finally { generating = false }
                            }
                        }) { Text("Generate PDF") }
                    }
                }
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
    GitHubandroidlibTheme {
        Greeting("Android")
    }
}