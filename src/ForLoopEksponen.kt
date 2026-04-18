fun main(args: Array<String>) {

    println("Kalkulator Pangkat")

    println("Masukkan angka:")
    val a = readLine()!!.toInt()

    println("Masukkan pangkat:")
    val n = readLine()!!.toInt()

    var result = a

    for (i in 1 until n) {
        result *= a
    }

    println("Hasil: $result")
}