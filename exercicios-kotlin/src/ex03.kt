fun main () {
    println("Qual seu nome?")
    val nome = readLine()
    println("Qual seu salário")
    val salario = readln()!!.toDouble()
    println("O funcionário $nome tem um salário de $salario")
}
