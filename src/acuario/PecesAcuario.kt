package acuario

// Clase abstracta
abstract class Pez {
    abstract val color: String
}

// Interfaz con una acción común
interface AccionPez {
    fun comer()
}

// Implementaciones
class Tiburon : Pez(), AccionPez {
    override val color = "gris"
    override fun comer() = println("cazar y comer peces")
}

class PezPayaso : Pez(), AccionPez {
    override val color = "dorado"
    override fun comer() = println("comer algas")
}
