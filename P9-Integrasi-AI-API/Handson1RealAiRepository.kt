package com.itera.pam.p10.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p10.AiRepository
import com.itera.pam.p10.GEMINI_API_KEY
import com.itera.pam.p10.GEMINI_BASE_URL
import com.itera.pam.p10.GEMINI_MODEL
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.http.isSuccess
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

// Hands-on 1: Panggil AI API Dasar (Gemini)

@Serializable
data class GeminiPart(val text: String)

@Serializable
data class GeminiContent(val parts: List<GeminiPart>)

@Serializable
data class GeminiRequest(val contents: List<GeminiContent>)

@Serializable
data class GeminiCandidate(val content: GeminiContent? = null)

@Serializable
data class GeminiResponse(val candidates: List<GeminiCandidate>? = null)

class RealAiRepository(
    private val client: HttpClient = HttpClient {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
    }
) : AiRepository {

    override suspend fun ask(prompt: String): Result<String> {
        return try {
            // 1. Request body
            val requestBody = GeminiRequest(
                contents = listOf(GeminiContent(listOf(GeminiPart(prompt))))
            )
            // 2. POST ke generateContent. Kunci dikirim lewat header, bukan di URL,
            //    supaya tidak ikut tampil kalau pesan error berisi URL.
            val response = client.post("$GEMINI_BASE_URL/$GEMINI_MODEL:generateContent") {
                header("x-goog-api-key", GEMINI_API_KEY)
                contentType(ContentType.Application.Json)
                setBody(requestBody)
            }
            // HTTP 4xx/5xx (kunci salah, kuota habis, model tidak ada) dijadikan failure
            if (!response.status.isSuccess()) {
                return Result.failure(
                    Exception("HTTP ${response.status.value}: ${response.bodyAsText().take(200)}")
                )
            }
            // 3. Parsing
            val geminiResponse = response.body<GeminiResponse>()
            // 4. Ambil teks jawaban
            val text = geminiResponse.candidates?.firstOrNull()
                ?.content?.parts?.firstOrNull()?.text
            if (text == null) {
                Result.failure(Exception("Tidak ada jawaban dari Gemini (mungkin kena safety filter)"))
            } else {
                Result.success(text)
            }
        } catch (e: CancellationException) {
            throw e // pembatalan coroutine jangan ditelan
        } catch (e: Exception) {
            // 5. Network error, timeout, JSON rusak, dan sebagainya
            Result.failure(e)
        }
    }
}

@Composable
fun Handson1Screen() {
    var input by remember { mutableStateOf("Apa itu Kotlin Multiplatform? Jawab singkat.") }
    var result by remember { mutableStateOf("(belum ada jawaban)") }
    var memuat by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val repository = remember { RealAiRepository() }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 1: Panggil Gemini API")
        Text("Butuh GEMINI_API_KEY asli di ApiConfig.kt. Sebelum diisi, tombol ini akan gagal (wajar).")
        OutlinedTextField(value = input, onValueChange = { input = it }, label = { Text("Pertanyaan") })
        Button(
            onClick = {
                scope.launch {
                    memuat = true
                    result = repository.ask(input).fold(
                        onSuccess = { it },
                        onFailure = { "Error: ${it.message}" }
                    )
                    memuat = false
                }
            },
            enabled = !memuat && input.isNotBlank()
        ) {
            Text(if (memuat) "Menunggu jawaban..." else "Tanya AI (Real)")
        }
        Text(result)
    }
}