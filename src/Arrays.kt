import kotlin.random.Random

fun main() {
    val frequencia = IntArray(1000) { Random.nextInt(60, 200) }
    var minima: Int
    var maxima: Int
    var dentroDelRango: Int = 0
    var porEncimaDelRango: Int = 0
    var porDebajoDelRango: Int = 0

    do {
        println("Introduce la frequencia minima del rango (més alta, ex: 160):")
        minima = readln().toIntOrNull() ?: -1
        println("Introduce la frequencia maxima del rango (més baixa, ex: 120):")
        maxima = readln().toIntOrNull() ?: -1

        when {
            minima !in 60..200 || maxima !in 60..200 -> {
                println("Has d'introduir un números vàlid entre 60 i 200.")
            }
            minima <= maxima -> {
                println("El primero tiene que ser mas grande que el primero ")
            }
            else -> {
                println("Datos introducidos correctamente: interval [$minima - $maxima]")
                break
            }
        }
        println("Vuelve a introducir los datos...")
    } while (true)

    val limitInferior = maxima
    val limitSuperior = minima

    for (i in frequencia) {
        when {
            i < limitInferior -> porDebajoDelRango++
            i > limitSuperior -> porEncimaDelRango++
            else -> dentroDelRango++
        }
    }

    val total = frequencia.size
    val porDentro = (dentroDelRango * 100.0 / total).format(2)
    val porDebajo = (porDebajoDelRango * 100.0 / total).format(2)
    val porEncima = (porEncimaDelRango * 100.0 / total).format(2)

    println("=".repeat(50))
    println("RESULTATS DE L'ANÀLISI DE FREQUÈNCIES CARDÍAQUES")
    println("=".repeat(50))
    println("Total de registres: $total")
    println("Interval analitzat: [$minima - $maxima] ppm")
    println("=".repeat(50))
    println("Dins l'interval: $dentroDelRango vegades → $porDentro%")
    println("Per sota (<$minima): $porDebajoDelRango vegades → $porDebajo%")
    println("Per sobre (>$maxima): $porEncimaDelRango vegades → $porEncima%")
    println("=".repeat(50))
}

fun Double.format(decimals: Int) = "%.${decimals}f".format(this)
