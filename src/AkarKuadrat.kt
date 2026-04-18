import kotlin.math.sqrt

fun main(args: Array<String>) {

    print("Masukkan angka: ")
    val a = readLine()!!.toDouble()

    if (a > 0) {
        println("Akar: ${sqrt(a)}")
    } else {
        println("Tidak bisa akar negatif")
    }
}