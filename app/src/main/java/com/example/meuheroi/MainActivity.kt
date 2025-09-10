package com.example.meuheroi

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editNome = findViewById<EditText>(R.id.editNomeHeroi)
        val btnCriar = findViewById<Button>(R.id.btnCriarPerfil)

        // Recupera nome salvo
        val prefs = getSharedPreferences("HeroPrefs", Context.MODE_PRIVATE)
        val nomeSalvo = prefs.getString("nomeHeroi", "")
        editNome.setText(nomeSalvo)

        btnCriar.setOnClickListener {
            val nome = editNome.text.toString()

            // Salva no SharedPreferences
            prefs.edit().putString("nomeHeroi", nome).apply()

            val intent = Intent(this, CriacaoHeroiActivity::class.java)
            intent.putExtra("nomeHeroi", nome)
            startActivity(intent)
        }
    }
}