
package com.example.myinventario20

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast

class AgregarActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_agregar)

        findViewById<Button>(R.id.btnGuardar).setOnClickListener {
            Toast.makeText(
                this,
                R.string.mensaje_guardado,
                Toast.LENGTH_SHORT
            ).show()

            startActivity(Intent(this, ListaActivity::class.java))
            finish()
        }

        findViewById<Button>(R.id.btnVolverAgregar).setOnClickListener {
            finish()
        }
    }
}
