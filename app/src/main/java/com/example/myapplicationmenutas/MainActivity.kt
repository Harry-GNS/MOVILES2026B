package com.example.myapplicationmenutas

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.PopupMenu
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 1. Menú de Opciones Superior (Toolbar)
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        // 2. Menú de Navegación Inferior (BottomNavigationView)
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.bottom_perfil -> Toast.makeText(this, "Menú Inferior: li_perfil", Toast.LENGTH_SHORT).show()
                R.id.bottom_cita -> Toast.makeText(this, "Menú Inferior: li_cita", Toast.LENGTH_SHORT).show()
                R.id.bottom_acercade -> Toast.makeText(this, "Menú Inferior: li_acercade", Toast.LENGTH_SHORT).show()
                R.id.bottom_cerrar -> {
                    Toast.makeText(this, "Cerrando...", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
            true
        }

        // 3. Menú Popup (Emergente)
        val btnPopupMenu = findViewById<Button>(R.id.btn_popup_menu)
        btnPopupMenu.setOnClickListener { view ->
            val popup = PopupMenu(this, view)
            popup.menuInflater.inflate(R.menu.menu_cita, popup.menu)
            popup.setOnMenuItemClickListener { item ->
                if (item.itemId == R.id.item_volver) {
                    Toast.makeText(this, "Regresando...", Toast.LENGTH_SHORT).show()
                    popup.dismiss()
                } else {
                    Toast.makeText(this, "Menú Popup: ${item.title}", Toast.LENGTH_SHORT).show()
                }
                true
            }
            popup.show()
        }

        // 4. Submenú Anidado
        val btnSubmenu = findViewById<Button>(R.id.btn_submenu)
        btnSubmenu.setOnClickListener { view ->
            val popup = PopupMenu(this, view)
            popup.menuInflater.inflate(R.menu.menu_acercade, popup.menu)
            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.item_volver, R.id.subitem_volver1, R.id.subitem_volver2 -> {
                        Toast.makeText(this, "Regresando...", Toast.LENGTH_SHORT).show()
                        popup.dismiss()
                        true
                    }
                    else -> {
                        Toast.makeText(this, "Submenú: ${item.title}", Toast.LENGTH_SHORT).show()
                        true
                    }
                }
            }
            popup.show()
        }
    }

    // 1. Inflar Menú de Opciones (Toolbar Superior)
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.mainmenu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.li_perfil -> Toast.makeText(this, "Menú Superior: li_perfil", Toast.LENGTH_SHORT).show()
            R.id.li_cita -> Toast.makeText(this, "Menú Superior: li_cita", Toast.LENGTH_SHORT).show()
            R.id.li_acercade -> Toast.makeText(this, "Menú Superior: li_acercade", Toast.LENGTH_SHORT).show()
            R.id.li_cerrar -> {
                Toast.makeText(this, "Cerrando...", Toast.LENGTH_SHORT).show()
                finish()
            }
            else -> return super.onOptionsItemSelected(item)
        }
        return true
    }
}