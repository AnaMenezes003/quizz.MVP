package com.example.project

data class Question(
    val pergunta: String,
    val opcoes: List<String>,
    val respostaCorretaIndex: Int,
    val explicacao: String
)
