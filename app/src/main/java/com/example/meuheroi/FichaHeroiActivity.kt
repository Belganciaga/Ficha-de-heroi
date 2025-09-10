package com.example.meuheroi

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class FichaHeroiActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ficha_heroi)

        val nome = intent.getStringExtra("nomeHeroi")
        val alinhamento = intent.getStringExtra("alinhamento")
        val poderes = intent.getStringArrayListExtra("poderes")
        val avatarResId = intent.getIntExtra("avatarResId", R.drawable.avatar1)

        val imgAvatar = findViewById<ImageView>(R.id.imgAvatarFinal)
        val txtNome = findViewById<TextView>(R.id.txtNomeFinal)
        val txtAlinhamento = findViewById<TextView>(R.id.txtAlinhamentoFinal)
        val txtPoderes = findViewById<TextView>(R.id.txtPoderesFinal)
        val rootLayout = findViewById<LinearLayout>(R.id.rootFicha) // root do XML

        // Atualiza informações
        imgAvatar.setImageResource(avatarResId)
        txtNome.text = "Codinome: $nome"
        txtAlinhamento.text = "Alinhamento: $alinhamento"
        txtPoderes.text = "Poderes: ${poderes?.joinToString(", ")}"

        // 🎨 Mudar a cor de fundo de acordo com a classe
        when (alinhamento) {
            "Herói" -> rootLayout.setBackgroundColor(getColor(R.color.azulHeroi))
            "Vilão" -> rootLayout.setBackgroundColor(getColor(R.color.vermelhoVilao))
            "Anti-herói" -> rootLayout.setBackgroundColor(getColor(R.color.cinzaAntiHeroi))
        }

        // Botão editar
        val btnEditar = findViewById<Button>(R.id.btnEditar)
        btnEditar.setOnClickListener { finish() }
    }
}
