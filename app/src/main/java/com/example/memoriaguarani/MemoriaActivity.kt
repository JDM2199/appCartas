package com.example.memoriaguarani

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.TypedValue
import android.widget.Button
import android.widget.GridLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MemoriaActivity : AppCompatActivity() {

    private lateinit var gridLayout: GridLayout
    private val handler = Handler(Looper.getMainLooper())

    private val cartas = mutableListOf<Carta>()
    private var cartaSeleccionada1: Button? = null
    private var cartaSeleccionada2: Button? = null
    private var index1: Int = -1
    private var index2: Int = -1
    private var parejasEncontradas = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_memoria)

        gridLayout = findViewById(R.id.gridCartas)
        gridLayout.setBackgroundColor(Color.BLACK)

        inicializarCartas()
        gridLayout.post { mostrarCartasMedianas() }
    }

    private fun inicializarCartas() {
        cartas.clear()
        val palabras = DataProvider.palabras.take(4)
        for (palabra in palabras) {
            cartas.add(Carta(palabra.palabra, false, palabra.traduccion, palabra.descripcion))
            cartas.add(Carta(palabra.palabra, false, palabra.traduccion, palabra.descripcion))
        }
        cartas.shuffle()
    }

    private fun mostrarCartasMedianas() {
        gridLayout.removeAllViews()
        val columnas = 2
        val filas = 4
        gridLayout.columnCount = columnas
        gridLayout.rowCount = filas

        val margen = 16
        val anchoCarta = ((gridLayout.width - (margen * (columnas + 1))) / columnas * 0.9f).toInt()

        for ((index, carta) in cartas.withIndex()) {
            val btn = Button(this)
            btn.setBackgroundResource(R.drawable.ard_back)
            btn.setTextColor(Color.BLACK)
            btn.text = ""
            btn.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f)
            btn.setPadding(4,4,4,4)

            val params = GridLayout.LayoutParams()
            params.width = anchoCarta
            params.height = anchoCarta
            params.setMargins(margen, margen, margen, margen)
            btn.layoutParams = params

            btn.setOnClickListener {
                if (carta.mostrada) return@setOnClickListener

                btn.text = carta.contenido
                btn.setBackgroundResource(R.drawable.card_front_fixed)
                carta.mostrada = true

                if (cartaSeleccionada1 == null) {
                    cartaSeleccionada1 = btn
                    index1 = index
                } else {
                    cartaSeleccionada2 = btn
                    index2 = index
                    handler.postDelayed({ verificarPareja() }, 500)
                }
            }

            gridLayout.addView(btn)
        }
    }

    private fun verificarPareja() {
        val carta1 = cartas[index1]
        val carta2 = cartas[index2]

        val btn1 = cartaSeleccionada1!!
        val btn2 = cartaSeleccionada2!!

        if (esParejaCorrecta(carta1, carta2)) {
            parejasEncontradas++

            btn1.text = "${carta1.traduccion}\n${carta1.descripcion}"
            btn2.text = "${carta2.traduccion}\n${carta2.descripcion}"
            btn1.setBackgroundColor(Color.GREEN)
            btn2.setBackgroundColor(Color.GREEN)

            if (parejasEncontradas == 4) {
                handler.postDelayed({
                    startActivity(Intent(this, MainMenuActivity::class.java))
                    finish()
                }, 1000)
            }
        } else {
            btn1.setBackgroundColor(Color.RED)
            btn2.setBackgroundColor(Color.RED)

            handler.postDelayed({
                carta1.mostrada = false
                carta2.mostrada = false
                btn1.text = ""
                btn2.text = ""
                btn1.setBackgroundResource(R.drawable.ard_back)
                btn2.setBackgroundResource(R.drawable.ard_back)
            }, 500)
        }

        cartaSeleccionada1 = null
        cartaSeleccionada2 = null
        index1 = -1
        index2 = -1
    }

    private fun esParejaCorrecta(c1: Carta, c2: Carta): Boolean {
        return c1.contenido == c2.contenido
    }
}

data class Carta(
    val contenido: String,
    var mostrada: Boolean,
    val traduccion: String,
    val descripcion: String
)
