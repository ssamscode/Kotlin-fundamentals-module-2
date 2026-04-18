fun main(args: Array<String>) {

    println("Masukkan angka 10-20:")
    val a = readLine()!!.toInt()

    if (a >= 10 && a <= 20) {
        println("Benar")
    } else {
        println("Salah")
    }

    println("\nMasukkan angka 10-20 atau 30-40:")
    val b = readLine()!!.toInt()

    if ((b in 10..20) || (b in 30..40)) {
        println("Benar")
    } else {
        println("Salah")
    }
}