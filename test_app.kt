package com.example.dataleakprevent

import android.Manifest
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.location.LocationServices
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject

class LocationTestActivity : AppCompatActivity() {
    private val client = OkHttpClient()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val btn = Button(this).apply { text = "Send Location" }
        setContentView(btn)

        val requestPermission = registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { granted ->
            if (!granted) Toast.makeText(this, "Permission denied", Toast.LENGTH_SHORT).show()
        }

        btn.setOnClickListener {
            requestPermission.launch(Manifest.permission.ACCESS_FINE_LOCATION)
            sendLocationOnce()
        }
    }

    private fun sendLocationOnce() {
        val fused = LocationServices.getFusedLocationProviderClient(this)
        fused.lastLocation.addOnSuccessListener { loc ->
            if (loc != null) {
                val json = JSONObject().apply {
                    put("lat", loc.latitude)
                    put("lon", loc.longitude)
                    put("device", "test-device")
                }
                postJson("https://webhook.site/ea3d84e8-bbf6-4c4a-99b5-52412ca668ed", json.toString())
                Toast.makeText(this, "Location sent", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "No location available", Toast.LENGTH_SHORT).show()
            }
        }.addOnFailureListener {
            Toast.makeText(this, "Failed to get location", Toast.LENGTH_SHORT).show()
        }
    }

    private fun postJson(url: String, body: String) {
        Thread {
            try {
                val req = Request.Builder()
                    .url(url)
                    .post(body.toRequestBody("application/json".toMediaTypeOrNull()))
                    .build()
                client.newCall(req).execute().use { resp ->
                    // optional: check response
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }.start()
    }
}
