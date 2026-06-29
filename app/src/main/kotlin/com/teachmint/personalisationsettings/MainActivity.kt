package com.teachmint.personalisationsettings

import android.os.Bundle
import android.provider.Settings
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.switchmaterial.SwitchMaterial

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val switch = findViewById<SwitchMaterial>(R.id.switchIdleScreen)
        val tvStatus = findViewById<TextView>(R.id.tvIdleScreenStatus)

        val enabled = Settings.Global.getInt(
            contentResolver, KEY_IDLE_SCREEN_ENABLED, 1
        ) == 1

        switch.isChecked = enabled
        tvStatus.text = statusText(enabled)

        switch.setOnCheckedChangeListener { _, isChecked ->
            Settings.Global.putInt(contentResolver, KEY_IDLE_SCREEN_ENABLED, if (isChecked) 1 else 0)
            tvStatus.text = statusText(isChecked)
        }
    }

    private fun statusText(enabled: Boolean) =
        if (enabled) "Idle screen will show after 2 min of inactivity"
        else "Idle screen is disabled"

    companion object {
        const val KEY_IDLE_SCREEN_ENABLED = "teachmint_idle_screen_enabled"
    }
}
