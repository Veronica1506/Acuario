package acuario

import kotlin.math.PI

open class Acuario(
    open var largo: Int = 100,
    open var ancho: Int = 20,
    open var alto: Int = 40
) {
    // Propiedad calculada con getter/setter
    open var volumen: Int
        get() = ancho * alto * largo / 1000  // 1000 cm^3 = 1 litro
        set(valor) {
            alto = (valor * 1000) / (ancho * largo)
        }

    // Propiedades sobrescribibles
    open val forma = "rectángulo"

    // Agua = 90% del volumen
    open var agua: Double = 0.0
        get() = volumen * 0.9

    fun imprimirTamano() {
        println(forma)
        println("Ancho: $ancho cm ")
        println("Largo: $largo cm ")
        println("Alto: $alto cm ")
        println("Volumen: $volumen l Agua: $agua l (${agua/volumen*100.0}% lleno)")
    }

    init {
        println("inicializando acuario")
    }

    // Constructor secundario: calcula alto a partir del nº de peces
    constructor(numeroDePeces: Int) : this() {
        // 2,000 cm^3 por pez + 10% extra
        val tanque = numeroDePeces * 2000 * 1.1
        alto = (tanque / (largo * ancho)).toInt()
    }
}

// Subclase: tanque cilíndrico (torre)
class TanqueTorre(
    override var alto: Int,
    var diametro: Int
) : Acuario(alto = alto, ancho = diametro, largo = diametro) {

    override var volumen: Int
        // Volumen cilindro = π * r^2 * h  (en litros)
        get() = (((ancho / 2.0) * (largo / 2.0) * alto * PI) / 1000).toInt()
        set(valor) {
            alto = ((valor * 1000 / PI) / ((ancho / 2.0) * (largo / 2.0))).toInt()
        }

    // Torre se llena a 80%
    override var agua: Double = 0.0
        get() = volumen * 0.8

    override val forma = "cilindro"
}
