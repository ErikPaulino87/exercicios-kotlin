fun main () {
    println("Digite um número:")
    val num = readln()!!.toInt()
    val antes = num - 1
    val depois = num + 1
    println("O antecessor de $num é $antes")
    println("O sucessor de $num é $depois")
}
