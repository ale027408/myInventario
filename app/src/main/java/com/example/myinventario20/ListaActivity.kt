
package com.example.myinventario20

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button

class ListaActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista)

        findViewById<Button>(R.id.btnVerDetalle).setOnClickListener {
            startActivity(Intent(this, DetalleActivity::class.java))
        }

        findViewById<Button>(R.id.btnAgregarProducto).setOnClickListener {
            startActivity(Intent(this, AgregarActivity::class.java))
        }

        findViewById<Button>(R.id.btnIrIA).setOnClickListener {
            startActivity(Intent(this, IAActivity::class.java))
        }
    }
}
