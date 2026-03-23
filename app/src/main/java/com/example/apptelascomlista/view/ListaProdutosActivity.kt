package com.example.apptelascomlista.view

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.apptelascomlista.R
import com.example.apptelascomlista.adapter.ProdutoAdapter
import com.example.apptelascomlista.model.ProdutoDaoImpl
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class ListaProdutosActivity : AppCompatActivity() {
    private val ProdutoDao = ProdutoDaoImpl()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lista_produtos)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val fabVolta = findViewById<FloatingActionButton>(R.id.fab_volta)
        val rvProduto = findViewById<RecyclerView>(R.id.rc_Produtos)
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation_categorias)

        rvProduto.layoutManager = LinearLayoutManager(this)

        val listaInicial = ProdutoDao.obterEletronicos()
        rvProduto.adapter = ProdutoAdapter(listaInicial)

        bottomNav.setOnItemSelectedListener { item ->
            val novaLista = when (item.itemId) {
                R.id.nav_eletronicos -> ProdutoDao.obterEletronicos()
                R.id.nav_roupas -> ProdutoDao.obterRoupas()
                R.id.nav_livros -> ProdutoDao.obterLivros()
                else -> emptyList()
            }

            rvProduto.adapter = ProdutoAdapter(novaLista)
            true
        }


        fabVolta.setOnClickListener {

            finish()
        }

    }


}