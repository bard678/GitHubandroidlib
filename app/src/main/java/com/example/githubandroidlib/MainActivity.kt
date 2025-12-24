package com.example.githubandroidlib

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import android.widget.Toast
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import com.example.githubandroidlib.ui.theme.GitHubandroidlibTheme
import com.pdf.pdfwriter.createPdfWithHeaderFooter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {
    companion object {
        private const val PDF_FILENAME = "pdfS.pdf"
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GitHubandroidlibTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding),
                        onCreatePdfClick = {
                            lifecycleScope.launch {
                                val pdfPath = withContext(Dispatchers.IO) {
                                    createPdfWithHeaderFooter(this@MainActivity, PDF_FILENAME)
                                    getExternalFilesDir(null)?.absolutePath + "/$PDF_FILENAME"
                                }
                                Toast.makeText(this@MainActivity, "PDF created at $pdfPath", Toast.LENGTH_LONG).show()
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier, onCreatePdfClick: () -> Unit) {
    Column(modifier = modifier) {
        Text(
            text = "Hello $name!"
        )
        Button(onClick = onCreatePdfClick) {
            Text("Create PDF")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    GitHubandroidlibTheme {
        Greeting("Android", onCreatePdfClick = {})
    }
}