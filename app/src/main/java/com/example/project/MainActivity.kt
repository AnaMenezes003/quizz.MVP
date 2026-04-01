package com.example.project

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {

    private lateinit var tvPergunta: TextView
    private lateinit var rgOpcoes: RadioGroup
    private lateinit var btnResponder: Button
    private lateinit var tvExplicacao: TextView

    private val perguntas = listOf(
        Question(
            pergunta = "Qual ativo estimula colágeno?",
            opcoes = listOf(
                "Vitamina C",
                "Óleo mineral",
                "Parafina",
                "Silicone"
            ),
            respostaCorretaIndex = 0,
            explicacao = "Vitamina C estimula a síntese de colágeno, atua como antioxidante e melhora firmeza e luminosidade."
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvPergunta = findViewById(R.id.tvPergunta)
        rgOpcoes = findViewById(R.id.rgOpcoes)
        btnResponder = findViewById(R.id.btnResponder)
        tvExplicacao = findViewById(R.id.tvExplicacao)

        carregarPergunta()

        btnResponder.setOnClickListener {
            verificarResposta()
        }
    }

    private fun carregarPergunta() {
        val pergunta = perguntas[0]

        tvPergunta.text = pergunta.pergunta
        rgOpcoes.removeAllViews()

        pergunta.opcoes.forEachIndexed { index, opcao ->
            val radioButton = RadioButton(this)
            radioButton.text = opcao
            radioButton.id = index
            rgOpcoes.addView(radioButton)
        }

        tvExplicacao.visibility = View.GONE
    }

    private fun verificarResposta() {
        val selecionadoId = rgOpcoes.checkedRadioButtonId

        if (selecionadoId == -1) {
            Toast.makeText(this, "Selecione uma opção", Toast.LENGTH_SHORT).show()
            return
        }

        val pergunta = perguntas[0]

        val correta = selecionadoId == pergunta.respostaCorretaIndex

        if (correta) {
            tvExplicacao.text = "Resposta correta!\n\n${pergunta.explicacao}"
        } else {
            tvExplicacao.text = "Resposta incorreta.\n\n${pergunta.explicacao}"
        }

        tvExplicacao.visibility = View.VISIBLE
    }
}
