package com.example.vidyarthibus

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var spinner: Spinner
    private lateinit var crowdText: TextView
    private lateinit var progressBar: ProgressBar
    private lateinit var reportButton: Button
    private lateinit var autoButton: Button
    private lateinit var resetButton: Button
    private lateinit var emergencyButton: Button
    private lateinit var driverButton: Button

    private lateinit var percentText: TextView
    private lateinit var seatText: TextView
    private lateinit var statusText: TextView
    private lateinit var reportCountText: TextView
    private lateinit var etaText: TextView
    private lateinit var weatherText: TextView
    private lateinit var aiText: TextView

    private var reportCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        spinner = findViewById(R.id.busSpinner)
        crowdText = findViewById(R.id.crowdText)
        progressBar = findViewById(R.id.crowdProgress)

        reportButton = findViewById(R.id.reportButton)
        autoButton = findViewById(R.id.autoButton)
        resetButton = findViewById(R.id.resetButton)
        emergencyButton = findViewById(R.id.emergencyButton)
        driverButton = findViewById(R.id.driverButton)

        percentText = findViewById(R.id.percentText)
        seatText = findViewById(R.id.seatText)
        statusText = findViewById(R.id.statusText)
        reportCountText = findViewById(R.id.reportCountText)
        etaText = findViewById(R.id.etaText)
        weatherText = findViewById(R.id.weatherText)
        aiText = findViewById(R.id.aiText)

        val routes = arrayOf(
            "Select Route",
            "Kolar Route",
            "Hoskote Route",
            "Whitefield Route",
            "KR Puram Route"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            routes
        )

        spinner.adapter = adapter

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {

            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {

                when (routes[position]) {

                    "Kolar Route" -> {

                        progressBar.progress = 25
                        percentText.text = "Bus Capacity: 25%"
                        seatText.text = "Seats Left: 32"
                        crowdText.text = "🟢 Bus Empty"
                        statusText.text = "Bus Status: Arriving"
                        reportCountText.text = "People Reporting: 5 Students"
                        etaText.text = "ETA: 12 mins"
                        weatherText.text = "Weather: Clear"
                        aiText.text = "AI Prediction: Bus may fill in 30 mins"
                    }

                    "Hoskote Route" -> {

                        progressBar.progress = 50
                        percentText.text = "Bus Capacity: 50%"
                        seatText.text = "Seats Left: 18"
                        crowdText.text = "🟠 Moderately Crowded"
                        statusText.text = "Bus Status: Moderate Crowd"
                        reportCountText.text = "People Reporting: 12 Students"
                        etaText.text = "ETA: 8 mins"
                        weatherText.text = "Weather: Slight Rain"
                        aiText.text = "AI Prediction: Bus may fill in 15 mins"
                    }

                    "Whitefield Route" -> {

                        progressBar.progress = 75
                        percentText.text = "Bus Capacity: 75%"
                        seatText.text = "Seats Left: 7"
                        crowdText.text = "🟠 Heavy Crowd"
                        statusText.text = "Bus Status: Nearing Full"
                        reportCountText.text = "People Reporting: 22 Students"
                        etaText.text = "ETA: 5 mins"
                        weatherText.text = "Weather: Heavy Traffic"
                        aiText.text = "AI Prediction: Bus may fill in 5 mins"
                    }

                    "KR Puram Route" -> {

                        progressBar.progress = 95
                        percentText.text = "Bus Capacity: 95%"
                        seatText.text = "Seats Left: 1"
                        crowdText.text = "🔴 Bus Full"
                        statusText.text = "Bus Status: Full Capacity"
                        reportCountText.text = "People Reporting: 38 Students"
                        etaText.text = "ETA: Arriving"
                        weatherText.text = "Weather: Rain Delay"
                        aiText.text = "AI Prediction: Bus Full"
                    }

                    else -> {

                        progressBar.progress = 0
                        percentText.text = "Bus Capacity: 0%"
                        seatText.text = "Seats Left: 0"
                        crowdText.text = "Select a Route"
                        statusText.text = "Bus Status: Waiting"
                        reportCountText.text = "People Reporting: 0 Students"
                        etaText.text = "ETA: --"
                        weatherText.text = "Weather: --"
                        aiText.text = "AI Prediction: --"
                    }
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {

            }
        }

        reportButton.setOnClickListener {

            Toast.makeText(
                this,
                "Location Verified Near Bus Route",
                Toast.LENGTH_SHORT
            ).show()

            Toast.makeText(
                this,
                "Live Crowd Updated",
                Toast.LENGTH_SHORT
            ).show()
        }

        autoButton.setOnClickListener {

            var reduced = progressBar.progress - 20

            if (reduced < 0) {
                reduced = 0
            }

            progressBar.progress = reduced

            percentText.text = "Bus Capacity: $reduced%"

            Toast.makeText(
                this,
                "Students shifted to Shared Auto",
                Toast.LENGTH_LONG
            ).show()
        }

        resetButton.setOnClickListener {

            progressBar.progress = 0

            percentText.text = "Bus Capacity: 0%"
            seatText.text = "Seats Left: 0"
            crowdText.text = "🟢 Bus Empty"
            statusText.text = "Bus Status: Reset"
            reportCountText.text = "People Reporting: 0 Students"

            Toast.makeText(
                this,
                "Crowd Meter Reset",
                Toast.LENGTH_SHORT
            ).show()
        }

        driverButton.setOnClickListener {

            Toast.makeText(
                this,
                "Driver Contact: 9876543210",
                Toast.LENGTH_LONG
            ).show()
        }

        emergencyButton.setOnClickListener {

            Toast.makeText(
                this,
                "Emergency Alert Sent",
                Toast.LENGTH_LONG
            ).show()
        }

        Toast.makeText(
            this,
            "Welcome to Vidyarthi-Bus",
            Toast.LENGTH_LONG
        ).show()
    }
}