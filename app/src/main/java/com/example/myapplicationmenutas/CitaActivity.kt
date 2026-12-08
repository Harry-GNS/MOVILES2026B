package com.example.myapplicationmenutas

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.PopupMenu
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CitaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cita)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        Toast.makeText(this, "Presiona el botón del centro para ver el Menú Popup", Toast.LENGTH_LONG).show()

        val btnPopup = findViewById<Button>(R.id.btn_popup)
        btnPopup.setOnClickListener { view ->
            val popup = PopupMenu(this, view)
            popup.menuInflater.inflate(R.menu.menu_cita, popup.menu)
            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.item_nueva_cita -> {
                        Toast.makeText(this, "Nueva Cita seleccionada", Toast.LENGTH_SHORT).show()
                        true
                    }
                    R.id.item_cancelar_cita -> {
                        Toast.makeText(this, "Cancelar Cita seleccionada", Toast.LENGTH_SHORT).show()
                        true
                    }
                    R.id.item_volver -> {
                        finish()
                        true
                    }
                    else -> false
                }
            }
            popup.show()
        }
    }
}