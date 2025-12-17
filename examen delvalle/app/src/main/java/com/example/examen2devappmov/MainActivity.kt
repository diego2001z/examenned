package com.example.examen2devappmov

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.examen2devappmov.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adaptador: LibroAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val listaLibros = obtenerListaLibros()

        adaptador = LibroAdapter(listaLibros) { libro ->
            abrirDetalle(libro)
        }

        binding.recyclerViewLibros.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewLibros.adapter = adaptador
    }

    override fun onResume() {
        super.onResume()
        cargarLibroDestacado()
    }

    private fun cargarLibroDestacado() {
        val preferencias = getSharedPreferences("mis_preferencias", MODE_PRIVATE)
        val tituloDestacado = preferencias.getString("libro_destacado", null)
        adaptador.tituloDestacado = tituloDestacado
        adaptador.notifyDataSetChanged()
    }

    private fun abrirDetalle(libro: Libro) {
        val intent = Intent(this, DetalleActivity::class.java)
        intent.putExtra("titulo", libro.titulo)
        intent.putExtra("autor", libro.autor)
        intent.putExtra("anio", libro.anio)
        startActivity(intent)
    }

    private fun obtenerListaLibros(): List<Libro> {
        return listOf(
            Libro("Cien años de soledad", "Gabriel García Márquez", 1967),
            Libro("Don Quijote de la Mancha", "Miguel de Cervantes", 1605),
            Libro("El principito", "Antoine de Saint-Exupéry", 1943),
            Libro("1984", "George Orwell", 1949),
            Libro("Orgullo y prejuicio", "Jane Austen", 1813),
            Libro("Crónica de una muerte anunciada", "Gabriel García Márquez", 1981),
            Libro("La casa de los espíritus", "Isabel Allende", 1982),
            Libro("El amor en los tiempos del cólera", "Gabriel García Márquez", 1985),
            Libro("Rayuela", "Julio Cortázar", 1963),
            Libro("Pedro Páramo", "Juan Rulfo", 1955),
            Libro("El túnel", "Ernesto Sabato", 1948)
        )
    }
}