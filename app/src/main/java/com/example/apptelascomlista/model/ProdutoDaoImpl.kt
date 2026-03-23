package com.example.apptelascomlista.model
import com.example.apptelascomlista.R
class ProdutoDaoImpl  : ProdutoDao {
    companion object{
        private val produtosEletronicos = mutableListOf<Produto>()
        private val produtosRoupas = mutableListOf<Produto>()
        private val produtosLivros =mutableListOf<Produto>()
    }
    override fun adicionarProduto(produto: Produto) {

    }

    override fun obterEletronicos(): List<Produto> {
        if (produtosEletronicos.isEmpty()) {
            produtosEletronicos.add(Produto("iPhone 15 Pro Max", "R$ 8.500,00", R.drawable.iphone_15_pro_max))
            produtosEletronicos.add(Produto("MacBook Air M2", "R$ 10.800,00", R.drawable.macbook_air_m2))
            produtosEletronicos.add(Produto("PlayStation 5 Slim", "R$ 3.700,00", R.drawable.playstation_5_slim))
            produtosEletronicos.add(Produto("Samsung Galaxy S24 Ultra", "R$ 7.200,00", R.drawable.s24_ultra))
            produtosEletronicos.add(Produto("Nintendo Switch OLED", "R$ 2.400,00", R.drawable.switch_oled))
            produtosEletronicos.add(Produto("Fone Sony WH-1000XM5", "R$ 2.100,00", R.drawable.fone_sony))
            produtosEletronicos.add(Produto("iPad Pro M2", "R$ 9.500,00", R.drawable.ipad_pro))
        }
        return produtosEletronicos
    }

    override fun obterRoupas(): List<Produto> {
        if (produtosRoupas.isEmpty()) {
            produtosRoupas.add(Produto("Tênis Nike Air Force 1", "R$ 799,90", R.drawable.tenis_nike_air_force))
            produtosRoupas.add(Produto("Moletom Adidas Originals", "R$ 349,00", R.drawable.moletom_adidas_originals))
            produtosRoupas.add(Produto("Jaqueta corta-vento Puma", "R$ 259,00", R.drawable.jaqueta_corta_vento_puma))
            produtosRoupas.add(Produto("Calça Levi's 501", "R$ 399,00", R.drawable.calca_levis))
            produtosRoupas.add(Produto("Boné New Era NY", "R$ 189,00", R.drawable.bone_new_era))
            produtosRoupas.add(Produto("Camisa Polo Lacoste", "R$ 450,00", R.drawable.polo_lacoste))
        }
        return produtosRoupas
    }

    override fun obterLivros(): List<Produto> {
        if (produtosLivros.isEmpty()) {
            produtosLivros.add(Produto("O Senhor dos Anéis", "R$ 150,00", R.drawable.o_senhor_dos_aneis))
            produtosLivros.add(Produto("Pai Rico, Pai Pobre", "R$ 65,00", R.drawable.pai_rico_pai_pobre))
            produtosLivros.add(Produto("O Código Da Vinci", "R$ 45,00", R.drawable.o_codigo_da_vinci))
            produtosLivros.add(Produto("Harry Potter e a Pedra Filosofal", "R$ 55,00", R.drawable.hp_pedra))
            produtosLivros.add(Produto("1984 - George Orwell", "R$ 40,00", R.drawable.livro_1984))
            produtosLivros.add(Produto("O Alquimista", "R$ 35,00", R.drawable.alquimista))
        }
        return produtosLivros
    }


}