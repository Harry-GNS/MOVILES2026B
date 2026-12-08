package com.example.myapplicationmenutas

import android.os.Bundle
import android.view.ContextMenu
import android.view.MenuItem
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PerfilActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_perfil)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        Toast.makeText(this, "Mantén presionado el texto del centro para ver el Menú Contextual", Toast.LENGTH_LONG).show()

        val textView = findViewById<TextView>(R.id.tv_context_trigger)
        registerForContextMenu(textView)
    }

    override fun onCreateContextMenu(menu: ContextMenu?, v: View?, menuInfo: ContextMenu.ContextMenuInfo?) {
        super.onCreateContextMenu(menu, v, menuInfo)
        menuInflater.inflate(R.menu.menu_perfil, menu)
        menu?.setHeaderTitle("Menú Contextual de Perfil")
    }

    override fun onContextItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.item_editar_perfil -> {
                Toast.makeText(this, "Editar Perfil seleccionado", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.item_cambiar_foto -> {
                Toast.makeText(this, "Cambiar Foto seleccionado", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.item_volver -> {
                finish()
                true
            }
            else -> super.onContextItemSelected(item)
        }
    }
}