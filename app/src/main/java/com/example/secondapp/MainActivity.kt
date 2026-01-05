package com.example.secondapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private val apiKey = "ca47f9ef5e1b02e2b116370bf09d1834"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etCity = findViewById<EditText>(R.id.etCity)
        val btnGetWeather = findViewById<Button>(R.id.btnGetWeather)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnGetWeather.setOnClickListener {
            val city = etCity.text.toString().trim()


            if (city.isNotEmpty()) {
                fetchWeather(city, tvResult)
            } else {
                Toast.makeText(this, "Enter city name", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun fetchWeather(city: String, tvResult: TextView) {

        RetrofitClient.instance.getWeather(city, apiKey)
            .enqueue(object : Callback<WeatherResponse> {

                override fun onResponse(
                    call: Call<WeatherResponse>,
                    response: Response<WeatherResponse>
                ) {
                    if (response.isSuccessful && response.body() != null) {
                        val data = response.body()!!

                        tvResult.text =
                            "City: ${data.name}\n" +
                                    "Temperature: ${data.main.temp} °C\n" +
                                    "Condition: ${data.weather[0].description}"
                    } else {
                        tvResult.text = "City not found"
                    }
                }

                override fun onFailure(call: Call<WeatherResponse>, t: Throwable) {
                    tvResult.text = "Error: ${t.message}"
                }
            })
    }
}
