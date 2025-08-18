fun main () {
    println("Digite quanto você tem na sua carteira:")
    val real = readln()!!.toDouble()
    val dolar = real / 5.40
    var dolarF = String.format("%.2f", dolar).toString()
    println("o valor de $real BRL em dólar é $dolarF USD")
}
