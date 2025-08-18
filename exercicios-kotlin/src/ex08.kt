fun main () {
    println("Digite uma distância em metros:")
    val metros = readln()!!.toDouble()
    val cm = metros * 100
    var polegadas = metros * 39.3701
    println("Distância de $metros metros")
    println("Distância de $cm Cm")
    println("Distância de $polegadas Polegadas")

}
