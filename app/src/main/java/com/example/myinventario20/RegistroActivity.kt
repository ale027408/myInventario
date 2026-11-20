
package com.example.myinventario20

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button

class RegistroActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        findViewById<Button>(R.id.btnRegistrar).setOnClickListener {
            startActivity(Intent(this, ListaActivity::class.java))
        }
    }
}
