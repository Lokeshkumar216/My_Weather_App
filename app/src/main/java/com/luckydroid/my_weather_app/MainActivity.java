package com.luckydroid.my_weather_app;


import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    // Declare UI components
    EditText cityname;
    Button btnGetWeather;
    TextView tvResult;

    // Replace this with YOUR OpenWeather API key
    String apiKey = "1301e897a2a26b5870991b5749b2b6f0";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Connect Java file with XML layout
        setContentView(R.layout.activity_main);

        // Link XML components with Java variables
        cityname = findViewById(R.id.cityname);
        btnGetWeather = findViewById(R.id.search);
        tvResult = findViewById(R.id.weather);

        // Button click listener
        btnGetWeather.setOnClickListener(view -> {

            // Get city name from EditText
            String city = cityname.getText().toString().trim();

            // Check if city is empty
            if (city.isEmpty()) {
                tvResult.setText("Please enter a city name");
            } else {
                // Call weather function
                getWeather(city);
            }
        });
    }

    // Method to fetch weather data from API
    private void getWeather(String city) {

        // API URL with city name and API key
        String url = "https://api.openweathermap.org/data/2.5/weather?q="
                + city + "&appid=" + apiKey + "&units=metric";

        // Create a GET request using Volley
        StringRequest request = new StringRequest(
                Request.Method.GET,
                url,

                // If response is successful
                response -> {
                    try {
                        // Convert response string into JSON object
                        JSONObject jsonObject = new JSONObject(response);

                        // Get main object (contains temperature & humidity)
                        JSONObject main = jsonObject.getJSONObject("main");

                        // Extract values from JSON
                        double temperature = main.getDouble("temp");
                        int humidity = main.getInt("humidity");

                        // Display result on screen
                        tvResult.setText(
                                "Temperature: " + temperature + " °C\n" +
                                        "Humidity: " + humidity + " %"
                        );

                    } catch (Exception e) {
                        // If JSON parsing fails
                        tvResult.setText("Error reading weather data");
                    }
                },

                // If error occurs (city not found, no internet, etc.)
                error -> tvResult.setText("City not found or Internet issue")
        );

        // Create request queue and add request
        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(request);
    }
}
