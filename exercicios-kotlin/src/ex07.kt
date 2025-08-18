fun main () {
    println("Digite um número:")
    val num = readln()!!.toDouble()
    val dobro = num * 2
    val terco = num / 3
    var tercoF = String.format("%.2f", terco).toString()
    println("O dobro de $num é $dobro")
    println("A terça parte de $num é $tercoF")
}
