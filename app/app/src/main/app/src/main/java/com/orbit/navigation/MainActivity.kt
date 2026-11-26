
package com.orbit.navigation

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 40, 32, 40)
            setBackgroundColor(Color.rgb(18, 22, 35))
        }

        val title = TextView(this).apply {
            text = "ORBIT NAVIGATION"
            textSize = 27f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Floating Navigation Assistant"
            textSize = 14f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        statusText = TextView(this).apply {
            textSize = 15f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 35, 0, 25)
        }

        val overlayButton = Button(this).apply {
            text = "Grant Overlay Permission"
            setOnClickListener {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    val intent = Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")
                    )
                    startActivity(intent)
                }
            }
        }

        val accessibilityButton = Button(this).apply {
            text = "Accessibility Settings"
            setOnClickListener {
                startActivity(
                    Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
                )
            }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(statusText)

        layout.addView(
            overlayButton,
            LinearLayout.LayoutParams(
                -1, -2
            ).apply {
                bottomMargin = 12
            }
        )

        layout.addView(
            accessibilityButton,
            LinearLayout.LayoutParams(-1, -2)
        )

        setContentView(layout)
        updateStatus()
    }

    override fun onResume() {
        super.onResume()

        if (::statusText.isInitialized) {
            updateStatus()
        }
    }

    private fun updateStatus() {
        val overlay = Settings.canDrawOverlays(this)

        statusText.text =
            "Overlay Permission: " +
            if (overlay) "Granted" else "Not Granted"
    }
}
