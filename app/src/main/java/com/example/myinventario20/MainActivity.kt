
package com.example.myinventario20

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import android.util.Patterns


class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtCorreo = findViewById<EditText>(R.id.edtCorreo)
        val edtPassword = findViewById<EditText>(R.id.edtPassword)

        findViewById<Button>(R.id.btnIngresar).setOnClickListener {

            val correo = edtCorreo.text.toString().trim()
            val password = edtPassword.text.toString()

            if (correo.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Completa los campos", Toast.LENGTH_SHORT).show()
            } else if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
                edtCorreo.error = "Correo inválido"
            } else if (password.length < 6) {
                edtPassword.error = "Mínimo 6 caracteres"
            } else {
                startActivity(Intent(this, ListaActivity::class.java))
            }

        }
        findViewById<Button>(R.id.btnIrRegistro).setOnClickListener {
            startActivity(Intent(this, RegistroActivity::class.java))
        }
    }
}
