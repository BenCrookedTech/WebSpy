package com.example.webspy

import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.io.IOException

private val client = OkHttpClient()
private val JSON = "application/json; charset=utf-8".toMediaType()

fun requestPairingCode(
    baseUrl: String,
    phone: String,
    onResult: (String?, String?) -> Unit
) {
    val bodyJson = JSONObject()
        .put("phoneNumber", phone)
        .toString()

    val body = bodyJson.toRequestBody(JSON)

    val request = Request.Builder()
        .url("$baseUrl/api/wa/pairing-code")
        .post(body)
        .build()

    client.newCall(request).enqueue(object : okhttp3.Callback {
        override fun onFailure(call: okhttp3.Call, e: IOException) {
            onResult(null, e.message)
        }

        override fun onResponse(call: okhttp3.Call, response: okhttp3.Response) {
            val text = response.body.string()
            try {
                val obj = JSONObject(text)
                if (obj.optBoolean("ok")) {
                    onResult(obj.getString("code"), null)
                } else {
                    onResult(null, obj.optString("error", "Unknown error"))
                }
            } catch (e: Exception) {
                onResult(null, "Bad response: ${e.message}")
            }
        }
    })
}
