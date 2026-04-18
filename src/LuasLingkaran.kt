import kotlin.math.PI

fun main(args: Array<String>) {

    print("Masukkan jari-jari: ")
    val r = readLine()!!.toDouble()

    val luas = PI * r * r
    val keliling = 2 * PI * r

    println("Luas: $luas")
    println("Keliling: $keliling")
}