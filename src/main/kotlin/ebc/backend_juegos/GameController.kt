package ebc.backend_juegos

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import kotlin.random.Random

@RestController
class GameController {

    @GetMapping("/loteria")
    fun jugarLoteria(): List<Int> {
        return List(6) { Random.nextInt(1, 51) }
    }

    var numeroSecretoAdivina = (1..20).random()
    @GetMapping("/adivina")
    fun adivinaNumero(@RequestParam numero: Int): String {
        return when {
            numero == numeroSecretoAdivina -> {
                val ganador = numeroSecretoAdivina

                numeroSecretoAdivina = (1..20).random()
                "¡Ganaste! El número era $ganador.\n ¡El numero a cambiado!"
            }
            numero < numeroSecretoAdivina -> "Fallaste. Tu número es muy bajo."
            else -> "Fallaste. Tu número es muy alto."
        }
    }

    @GetMapping("/par-impar")
    fun parOImpar(@RequestParam numero: Int): String {
        return if (numero % 2 == 0) {
            "El número $numero es PAR"
        } else {
            "El número $numero es IMPAR"
        }
    }

    data class Carta(val nombre: String, val valor: Int)

    @GetMapping("/carta")
    fun obtenerCarta(): String {
        val palos = listOf("Corazones", "Diamantes", "Tréboles", "Picas")
        val figuras = listOf("J", "Q", "K")
        val palo = palos.random()
        val numero = (1..13).random()

        val nombre: String
        val valor: Int

        if (numero == 1) { nombre = "As"; valor = 11 }
        else if (numero > 10) { nombre = figuras[numero - 11]; valor = 10 }
        else { nombre = "$numero"; valor = numero }

        return "$nombre de $palo|$valor"
    }


    @GetMapping("/jugar-dealer")
    fun turnoDealer(@RequestParam puntajeJugador: Int): String {
        if (puntajeJugador > 21) return "Te pasaste de 21. ¡Pierdes!"

        var puntajeDealer = 0
        var historia = "Dealer saca: "

        while (puntajeDealer < 17) {
            val carta = (1..10).random()
            puntajeDealer += carta
            historia += "[$carta] "
        }

        val resultado = when {
            puntajeDealer > 21 -> "Dealer se pasó ($puntajeDealer). ¡GANASTE! "
            puntajeDealer == puntajeJugador -> "Empate a $puntajeDealer. "
            puntajeDealer > puntajeJugador -> "Dealer ($puntajeDealer) gana a ($puntajeJugador). "
            else -> "Dealer ($puntajeDealer) pierde contra ($puntajeJugador). ¡GANASTE! "
        }
        return "$historia\n$resultado"
    }

}