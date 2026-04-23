package com.example.controles

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels // Si marca rojo, presiona Alt+Enter
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.controles.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        actualizarUI()

        binding.button2.setOnClickListener {
            viewModel.contador++ // Incrementamos el valor en el ViewModel
            actualizarUI()        // Refrescamos la pantalla
        }
    }

    private fun actualizarUI() {
        binding.textView3.text = "Contador: ${viewModel.contador}"
    }
}