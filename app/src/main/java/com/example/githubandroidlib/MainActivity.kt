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
                    PdfCreator(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun PdfCreator(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var isGenerating by remember { mutableStateOf(false) }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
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
                            createPdfWithHeaderFooter(context, "report.pdf")
                        }
                        Toast.makeText(context, "PDF Generated Successfully!", Toast.LENGTH_SHORT).show()
                    } catch (e: Exception) {
                        Toast.makeText(context, "Failed to generate PDF", Toast.LENGTH_SHORT).show()
                    } finally {
                        isGenerating = false
                    }
                }
            }) {
                Text("Generate PDF Report")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PdfCreatorPreview() {
    GitHubandroidlibTheme {
        PdfCreator()
    }
}
