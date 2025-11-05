package com.example.memoriaguarani

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class OrdenarPalabraActivity : AppCompatActivity() {

    private lateinit var palabrasPendientes: MutableList<PalabraGuarani>
    private lateinit var palabraActual: PalabraGuarani

    private lateinit var txtPregunta: TextView
    private lateinit var txtTraduccion: TextView
    private lateinit var btnOpcion1: Button
    private lateinit var btnOpcion2: Button
    private lateinit var btnOpcion3: Button
    private lateinit var btnSiguiente: Button
    private lateinit var btnSalir: Button

    private val handler = Handler(Looper.getMainLooper())
    private val colorNeutro = "#FFDDC1"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ordenar_palabra)

        txtPregunta = findViewById(R.id.txtPregunta)
        txtTraduccion = findViewById(R.id.txtTraduccion)
        btnOpcion1 = findViewById(R.id.btnOpcion1)
        btnOpcion2 = findViewById(R.id.btnOpcion2)
        btnOpcion3 = findViewById(R.id.btnOpcion3)
        btnSiguiente = findViewById(R.id.btnSiguiente)
        btnSalir = findViewById(R.id.btnSalir)

        btnSiguiente.isEnabled = false
        palabrasPendientes = DataProvider.palabras.toMutableList()
        palabrasPendientes.shuffle()

        mostrarNuevaPalabra()

        btnSiguiente.setOnClickListener {
            mostrarNuevaPalabra()
        }

        btnSalir.setOnClickListener {
            startActivity(Intent(this, MainMenuActivity::class.java))
            finish()
        }
    }

    private fun mostrarNuevaPalabra() {
        if (palabrasPendientes.isEmpty()) {
            startActivity(Intent(this, MainMenuActivity::class.java))
            finish()
            return
        }

        palabraActual = palabrasPendientes.removeAt(0)

        resetBotones()
        txtTraduccion.text = ""
        btnSiguiente.isEnabled = false
        txtPregunta.text = "Observa la palabra: ${palabraActual.palabra}"
        handler.postDelayed({
            mostrarOpciones()
        }, 1500)
    }

    private fun mostrarOpciones() {
        txtPregunta.text = "Selecciona la palabra correcta:"

        val opciones = mutableListOf<String>()
        opciones.add(palabraActual.palabra)

        while (opciones.size < 3) {
            val shuffled = palabraActual.palabra.toCharArray().toList().shuffled().joinToString("")
            if (shuffled !in opciones) opciones.add(shuffled)
        }

        opciones.shuffle()

        btnOpcion1.text = opciones[0]
        btnOpcion2.text = opciones[1]
        btnOpcion3.text = opciones[2]

        btnOpcion1.isEnabled = true
        btnOpcion2.isEnabled = true
        btnOpcion3.isEnabled = true

        val listener = { btn: Button ->
            if (btn.text == palabraActual.palabra) {
                btn.setBackgroundColor(Color.parseColor("#4CAF50"))
                val anim = AnimationUtils.loadAnimation(this, android.R.anim.fade_in)
                txtTraduccion.startAnimation(anim)
                txtTraduccion.text = "${palabraActual.traduccion}: ${palabraActual.descripcion}"

                if (palabrasPendientes.isEmpty()) {
                    handler.postDelayed({
                        startActivity(Intent(this, MainMenuActivity::class.java))
                        finish()
                    }, 1500)
                } else {
                    btnSiguiente.isEnabled = true
                }

            } else {
                btn.setBackgroundColor(Color.parseColor("#F44336"))
                handler.postDelayed({
                    btn.setBackgroundColor(Color.parseColor(colorNeutro))
                }, 500)
            }
        }

        btnOpcion1.setOnClickListener { listener(btnOpcion1) }
        btnOpcion2.setOnClickListener { listener(btnOpcion2) }
        btnOpcion3.setOnClickListener { listener(btnOpcion3) }
    }

    private fun resetBotones() {
        val botones = listOf(btnOpcion1, btnOpcion2, btnOpcion3)
        for (b in botones) {
            b.setBackgroundColor(Color.parseColor(colorNeutro))
            b.isEnabled = false
        }
    }
}
