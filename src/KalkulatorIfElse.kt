fun main(args: Array<String>) {

    println("Kalkulator")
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

    if (choice == 1) {
        result = a + b
    } else if (choice == 2) {
        result = a - b
    } else if (choice == 3) {
        result = a * b
    } else if (choice == 4) {
        result = a / b
    }

    if (choice in 1..4) {
        println("Hasil: $result")
    } else {
        println("Pilihan tidak valid")
    }
}