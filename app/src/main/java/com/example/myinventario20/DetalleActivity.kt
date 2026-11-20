
package com.example.myinventario20

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast

class DetalleActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        findViewById<Button>(R.id.btnEditar).setOnClickListener {
            startActivity(Intent(this, AgregarActivity::class.java))
        }

        findViewById<Button>(R.id.btnEliminar).setOnClickListener {
            Toast.makeText(
                this,
                R.string.mensaje_eliminado,
                Toast.LENGTH_SHORT
            ).show()
        }

        findViewById<Button>(R.id.btnVolverDetalle).setOnClickListener {
            finish()
        }
    }
}
