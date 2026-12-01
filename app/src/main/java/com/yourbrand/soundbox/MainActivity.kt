package com.yourbrand.soundbox

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 80, 48, 48)
        }

        val titleText = TextView(this).apply {
            text = "Soundbox Payment Alert"
            textSize = 24f
        }

        val infoText = TextView(this).apply {
            text = "\nपेमेंट नोटिफिकेशन की आवाज़ सुनने के लिए नीचे दिए गए बटन से Notification Access चालू करें।"
            textSize = 16f
        }

        val permissionButton = Button(this).apply {
            text = "\nNotification Permission खोलें"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
            }
        }

        layout.addView(titleText)
        layout.addView(infoText)
        layout.addView(permissionButton)
        setContentView(layout)
    }
}
