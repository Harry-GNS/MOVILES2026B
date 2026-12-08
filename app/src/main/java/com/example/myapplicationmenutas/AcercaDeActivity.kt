package com.example.myapplicationmenutas

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AcercaDeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_acercade)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        Toast.makeText(this, "Toca los 3 puntos arriba a la derecha para ver los Submenús", Toast.LENGTH_LONG).show()
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_acercade, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.subitem_version -> {
                Toast.makeText(this, "Versión v1.0.0", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.subitem_licencia -> {
                Toast.makeText(this, "Licencia Apache 2.0", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.subitem_email -> {
                Toast.makeText(this, "Correo: contacto@ejemplo.com", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.subitem_soporte -> {
                Toast.makeText(this, "Abriendo Soporte Técnico...", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.item_volver -> {
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}