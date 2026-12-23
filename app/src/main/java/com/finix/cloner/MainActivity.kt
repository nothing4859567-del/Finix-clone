package com.finix.cloner

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 96, 48, 48)
            setBackgroundColor(0xFF0B3D3C.toInt())
        }

        val title = TextView(this).apply {
            text = "Finix Cloner v0.1"
            textSize = 26f
            setTextColor(0xFF12B3A8.toInt())
        }
        root.addView(title)

        val status = TextView(this).apply {
            text = if (hasWorkProfile()) "Work Profile: সক্রিয়" else "Work Profile: নেই"
            textSize = 16f
            setTextColor(0xFFE6F4F2.toInt())
            setPadding(0, 24, 0, 24)
        }
        root.addView(status)

        val btn = Button(this).apply {
            text = "Work Profile সেটআপ"
            setOnClickListener {
                try {
                    startActivity(Intent("android.app.action.PROVISION_MANAGED_PROFILE"))
                } catch (e: Exception) { }
            }
        }
        root.addView(btn)

        setContentView(root)
    }

    private fun hasWorkProfile(): Boolean {
        val um = getSystemService(USER_SERVICE) as android.os.UserManager
        return um.isManagedProfile
    }
}
