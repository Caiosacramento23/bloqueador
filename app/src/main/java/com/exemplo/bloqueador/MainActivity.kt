package com.exemplo.bloqueador

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        status = TextView(this).apply {
            textSize = 20f
            gravity = Gravity.CENTER
        }

        val botao = Button(this).apply {
            text = "Abrir acesso a notificações"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
            }
        }

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(64, 64, 64, 64)
            addView(status)
            addView(botao)
        }
        setContentView(layout)
    }

    override fun onResume() {
        super.onResume()
        status.text = if (acessoConcedido()) {
            "Bloqueio ATIVO.\nTodas as notificações estão sendo canceladas."
        } else {
            "Bloqueio INATIVO.\nConceda o acesso a notificações a este app."
        }
    }

    private fun acessoConcedido(): Boolean {
        val permitidos = Settings.Secure.getString(contentResolver, "enabled_notification_listeners")
        return permitidos?.contains(packageName) == true
    }
}
