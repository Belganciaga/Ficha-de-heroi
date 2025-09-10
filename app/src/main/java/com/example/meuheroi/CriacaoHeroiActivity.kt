package com.example.meuheroi

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CriacaoHeroiActivity : AppCompatActivity() {

    private val avatares = arrayOf(
        R.drawable.avatar1,
        R.drawable.avatar2,
        R.drawable.avatar3
    )
    private var avatarIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_criacao_heroi)

        val nomeHeroi = intent.getStringExtra("nomeHeroi") ?: "Herói"
        val txtBemVindo = findViewById<TextView>(R.id.txtBemVindo)
        val radioGroup = findViewById<RadioGroup>(R.id.radioGroupAlinhamento)
        val cbVoo = findViewById<CheckBox>(R.id.cbVoo)
        val cbForca = findViewById<CheckBox>(R.id.cbForca)
        val cbTelepatia = findViewById<CheckBox>(R.id.cbTelepatia)
        val cbVelocidade = findViewById<CheckBox>(R.id.cbVelocidade)
        val imgAvatar = findViewById<ImageView>(R.id.imgAvatar)
        val btnGerar = findViewById<Button>(R.id.btnGerarFicha)

        txtBemVindo.text = "Personalize o perfil de: $nomeHeroi"
        imgAvatar.setImageResource(avatares[avatarIndex])

        imgAvatar.setOnClickListener {
            avatarIndex = (avatarIndex + 1) % avatares.size
            imgAvatar.setImageResource(avatares[avatarIndex])
        }

        btnGerar.setOnClickListener {
            val alinhamentoId = radioGroup.checkedRadioButtonId
            val alinhamento = findViewById<RadioButton>(alinhamentoId)?.text.toString()

            val poderes = arrayListOf<String>()
            if (cbVoo.isChecked) poderes.add("Voo")
            if (cbForca.isChecked) poderes.add("Super-força")
            if (cbTelepatia.isChecked) poderes.add("Telepatia")
            if (cbVelocidade.isChecked) poderes.add("Super-velocidade")

            val intent = Intent(this, FichaHeroiActivity::class.java)
            intent.putExtra("nomeHeroi", nomeHeroi)
            intent.putExtra("alinhamento", alinhamento)
            intent.putStringArrayListExtra("poderes", poderes)
            intent.putExtra("avatarResId", avatares[avatarIndex])
            startActivity(intent)
        }
    }
}