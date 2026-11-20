
package com.example.myinventario20

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class IAActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ia)

        findViewById<Button>(R.id.btnPreguntar).setOnClickListener {
            findViewById<TextView>(R.id.txtRespuestaIA)
                .setText(R.string.ia_respuesta)

            Toast.makeText(
                this,
                R.string.mensaje_ia,
                Toast.LENGTH_SHORT
            ).show()
        }

        findViewById<Button>(R.id.btnVolverIA).setOnClickListener {
            finish()
        }
    }
}
