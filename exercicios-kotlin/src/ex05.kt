fun main () {
    println("Digite uma nota:")
    val nota1 = readln()!!.toDouble()
    println("Digite outra nota:")
    val nota2 = readln()!!.toDouble()
    val media = (nota1 + nota2) / 2
    println("A média entre $nota1 e $nota2 é igual a $media")
}
