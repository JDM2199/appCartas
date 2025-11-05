package com.example.memoriaguarani

data class PalabraGuarani(
    val palabra: String,
    val traduccion: String,
    val descripcion: String
)

object DataProvider {
    val palabras = listOf(
        PalabraGuarani("TUMPA", "Dios", "Ser supremo en la cosmovisión Guaraní"),
        PalabraGuarani("ÑANDUTÍ", "Telaraña", "Símbolo de unión y conexión"),
        PalabraGuarani("YVY", "Tierra", "Elemento sagrado de la naturaleza"),
        PalabraGuarani("KARAI", "Señor", "Figura de respeto o autoridad")
    )
}
