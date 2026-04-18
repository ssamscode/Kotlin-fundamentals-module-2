fun main(args: Array<String>) {

    println("Kalkulator")
    var lanjut = "yes"

    while (lanjut == "yes") {

        println("Masukkan angka pertama:")
        val a = readLine()!!.toDouble()

        println("Masukkan angka kedua:")
        val b = readLine()!!.toDouble()

        println("Pilih operasi:")
        println("1 +")
        println("2 -")
        println("3 *")
        println("4 /")

        val choice = readLine()!!.toInt()
        var result = 0.0

        when (choice) {
            1 -> result = a + b
            2 -> result = a - b
            3 -> result = a * b
            4 -> result = a / b
        }

        if (choice in 1..4) {
            println("Hasil: $result")
        } else {
            println("Pilihan salah")
        }

        println("Mau lanjut? (yes/no)")
        lanjut = readLine()!!
    }

    println("Terima kasih")
}