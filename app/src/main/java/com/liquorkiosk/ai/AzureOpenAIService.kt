package com.liquorkiosk.ai

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.*
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import org.json.JSONObject

class AzureOpenAIService {

    private val endpoint =
        "https://eastus.api.cognitive.microsoft.com/"

    private val apiKey = "9wbqIeyn9TQMEVSEgBFWCxZm0ohvHRXgyUqkgLLAaODKG0ZILkkPJQQJ99CBACYeBjFXJ3w3AAAYACOGJIwG"

    suspend fun getResponse(message: String): String =
        withContext(Dispatchers.IO) {

            val client = OkHttpClient()

            val json = JSONObject()
            json.put("messages", listOf(
                mapOf("role" to "system", "content" to "You are a liquor store assistant."),
                mapOf("role" to "user", "content" to message)
            ))
            json.put("max_tokens", 200)

            val body = RequestBody.create(
                "application/json".toMediaTypeOrNull(),
                json.toString()
            )

            val request = Request.Builder()
                .url(endpoint)
                .addHeader("api-key", apiKey)
                .post(body)
                .build()

            val response = client.newCall(request).execute()
            val result = JSONObject(response.body!!.string())

            result.getJSONArray("choices")
                .getJSONObject(0)
                .getJSONObject("message")
                .getString("content")
        }
}