package com.example.githubandroidlib

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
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
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PdfCreatorScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun PdfCreatorScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var isGenerating by remember { mutableStateOf(false) }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (isGenerating) {
            CircularProgressIndicator(
                modifier = Modifier.semantics {
                    contentDescription = "Generating PDF"
                }
            )
        } else {
            Button(onClick = {
                isGenerating = true
                scope.launch {
                    try {
                        withContext(Dispatchers.IO) {
                            createPdfWithHeaderFooter(context, "pdfS.pdf")
                        }
                        Toast.makeText(context, "PDF generated successfully!", Toast.LENGTH_SHORT).show()
                    } catch (e: Exception) {
                        Toast.makeText(context, "Failed to generate PDF", Toast.LENGTH_SHORT).show()
                    } finally {
                        isGenerating = false
                    }
                }
            }) {
                Text(text = "Generate PDF")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PdfCreatorScreenPreview() {
    GitHubandroidlibTheme {
        PdfCreatorScreen()
    }
}
