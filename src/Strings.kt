fun main() {
    var palabraPorBuscar: String
    var cunastasVecesAparece: Int = 0
    var texto: String

    do {
        println("=".repeat(67))
        println("Muy buenas este es el codigo de buscar palabara lito para comensar:")
        println("=".repeat(67))

        println("introducir el texto que quieras no importa la longitud del texto:")
        texto = readln()

        if (texto.isEmpty()) {
            println("ERROR: el texto que has introducido no cumple los requisitos")
            continue
        } else {
            println("El texto introcudido cumple con los requisitos")
        }

        println("introducir la palabra que quieres cuantas veces se repita:")
        palabraPorBuscar = readln()

        if (palabraPorBuscar.isEmpty()) {
            println("ERROR: el texto que has introducido no cumple los requisitos")
            continue
        } else {
            println("El texto introcudido cumple con los requisitos")
        }
        break
    } while (true)

    val palabras = texto.split(Regex("\\s+"))

    for (palabra in palabras) {
        if (palabra.equals(palabraPorBuscar, ignoreCase = true)) {
            cunastasVecesAparece++
        }
    }

    // Mostrem el resultat
    println("=".repeat(67))
    println("RESULTAT:")
    println("La paraula '$palabraPorBuscar' apareix $cunastasVecesAparece cop(s) al text.")
    println("=".repeat(67))
}