package com.example.meuterceiroapp_semana_3

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        //val texto: TextView = findViewById(R.id.textDnome)
        val botao: Button = findViewById(R.id.btnEntrar)
        val txtMensagem: TextView = findViewById(R.id.txtMensagem)
        val nome_Form: EditText = findViewById(R.id.editText)
        val imgAvatar: ImageView = findViewById(R.id.imgAvatar)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        botao.setOnClickListener {
            val nome: String = nome_Form.text.toString().trim()
            if (nome.isNotEmpty()) {
                txtMensagem.text = "Olá, $nome!"
               imgAvatar.setImageResource(R.drawable.javatar)

            } else {
                txtMensagem.text = "Por favor, digite seu nome."

            }
        }

    }
}

private fun ImageView.setImageDrawable(drawable: Int) {}

