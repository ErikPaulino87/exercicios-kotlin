//Desenvolva uma programa em kotlin que leia os valores de A, B e C de uma
//equação do segundo grau e mostre o valor de Delta. (formula Δ = b2 – 4ac)

import kotlin.math.pow

fun main () {
    println("Digite o valor de A:")
    val a = readln()!!.toDouble()
    println("Digite o valor de B:")
    val b = readln()!!.toDouble()
    println("Digite o valor de C:")
    val c = readln()!!.toDouble()
    val total = 4 * a * c
    val total2 = b.pow(2)
    val delta = total2 - total
    println("O valor de Delta é $delta")

}