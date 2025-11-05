package com.example.memoriaguarani

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.memoriaguarani.databinding.ActivityMainMenuBinding

class MainMenuActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainMenuBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainMenuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnJuegoMemoria.setOnClickListener {
            val intent = Intent(this, MemoriaActivity::class.java)
            startActivity(intent)
        }

        binding.btnJuegoOrdenar.setOnClickListener {
            val intent = Intent(this, OrdenarPalabraActivity::class.java)
            startActivity(intent)
        }
    }
}
