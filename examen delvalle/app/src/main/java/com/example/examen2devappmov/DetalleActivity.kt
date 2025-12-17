package com.example.examen2devappmov

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.examen2devappmov.databinding.ActivityDetalleBinding

class DetalleActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetalleBinding
    private lateinit var libroActual: Libro

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetalleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val titulo = intent.getStringExtra("titulo") ?: ""
        val autor = intent.getStringExtra("autor") ?: ""
        val anio = intent.getIntExtra("anio", 0)

        libroActual = Libro(titulo, autor, anio)
        binding.libro = libroActual

        binding.btnGuardar.setOnClickListener {
            guardarEnPreferencias()
        }
    }

    private fun guardarEnPreferencias() {
        val preferencias = getSharedPreferences("mis_preferencias", MODE_PRIVATE)
        val editor = preferencias.edit()
        editor.putString("libro_destacado", libroActual.titulo)
        editor.apply()

        Toast.makeText(this, "Libro guardado como destacado", Toast.LENGTH_SHORT).show()
        finish()
    }
}