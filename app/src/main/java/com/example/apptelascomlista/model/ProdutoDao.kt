package com.example.apptelascomlista.model

import com.example.apptelascomlista.R

interface ProdutoDao {
    fun adicionarProduto(produto: Produto)
    fun obterEletronicos(): List<Produto>
    fun obterRoupas(): List<Produto>
    fun obterLivros(): List<Produto>
}