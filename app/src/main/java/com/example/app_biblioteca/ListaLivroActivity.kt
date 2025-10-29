package com.example.app_biblioteca

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListaLivroActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lista_livro)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val recyclerView = findViewById<RecyclerView>(R.id.recycler_view_livros)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val listaLivros = listOf(
            Livro("Inovação", "TERRA, José Cláudio Cyrineu", "Disponível", R.drawable.inovacao),
            Livro("Administração", "CARAVANTES, Cláudia B.; KLOECKNER, Mônica C.;", "Indisponível", R.drawable.administracao),
            Livro("Gestão", "SOUSA, José Manuel Meireles de", "Disponível", R.drawable.gestao),
            Livro("Marketing", "GRÖNROOS, Christian", "Disponível", R.drawable.marketing),
            Livro("O Poder do Hábito", "Duhigg, Charles", "Indisponível", R.drawable.habito),
            Livro("Pai Rico, Pai Pobre", "LECHTER, Sharon L.; KIYOSAKI, Robert T.", "Disponível", R.drawable.pairico),
            Livro("A Arte da Guerra", "SUN, Tzu", "Disponível", R.drawable.artedaguerra),
            Livro("O Monge e o Executivo", "HUNTER, James C", "Indisponível", R.drawable.monge),
            Livro("Mindset: A Nova Psicologia do Sucesso", "DWECK, Carol S.", "Disponível", R.drawable.mindset),
            Livro("O essencial hábito de conferir", "MARINS, Luiz", "Disponível", R.drawable.habitos)
        )

        recyclerView.adapter = LivroAdapter(listaLivros)
    }
}
