package leyva.orlando.thecheezery_leyvaOrlando

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu)

        // Botones del menú
        val btnCold: Button = findViewById(R.id.button_cold_drinks)
        val btnHot: Button = findViewById(R.id.button_hot_drinks)
        val btnSweets: Button = findViewById(R.id.button_sweets)
        val btnSalties: Button = findViewById(R.id.button_salties)
        val btnCombos: Button = findViewById(R.id.button_combos)
        val btnCustom: Button = findViewById(R.id.button_custom)

        // Cada botón envía una categoría distinta a ProductosActivity
        btnCold.setOnClickListener {
            abrirCategoria("coldDrinks")
        }

        btnHot.setOnClickListener {
            abrirCategoria("hotDrinks")
        }

        btnSweets.setOnClickListener {
            abrirCategoria("sweets")
        }

        btnSalties.setOnClickListener {
            abrirCategoria("salties")
        }

        btnCombos.setOnClickListener {
            abrirCategoria("combos")
        }

        btnCustom.setOnClickListener {
            abrirCategoria("custom")
        }
    }

    private fun abrirCategoria(categoria: String) {
        val intent = Intent(this, ProductosActivity::class.java)
        intent.putExtra("category", categoria)
        startActivity(intent)
    }
}