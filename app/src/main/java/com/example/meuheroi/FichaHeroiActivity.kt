package com.example.meuheroi


import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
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

        imgAvatar.setImageResource(avatarResId)
        txtNome.text = "Codinome: $nome"
        txtAlinhamento.text = "Alinhamento: $alinhamento"
        txtPoderes.text = "Poderes: ${poderes?.joinToString(", ")}"

        // Bônus: botão editar
        val btnEditar = findViewById<Button>(R.id.btnEditar)
        btnEditar.setOnClickListener {
            finish() // volta pra criação
        }
    }
}
