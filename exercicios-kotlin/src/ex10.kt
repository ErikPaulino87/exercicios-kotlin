/**Faça um programa em kotlin que leia a largura e altura de uma parede, calcule e
mostre a área a ser pintada e a quantidade de tinta necessária para o serviço,
sabendo que cada litro de tinta pinta uma área de 2 metros quadrados.*/

fun main () {
    println("Digite a altura:")
    val altura = readln()!!.toDouble()
    println("Digite a largura:")
    val largura = readln()!!.toDouble()
    val total = altura * largura
    val tinta = total / 2
    println("A área a ser pintada é de $total metros e precisará de $tinta litros")
}

