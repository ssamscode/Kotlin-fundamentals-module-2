fun main(args: Array<String>) {

    if (15 > 5)
        println("True")

    println("Program lanjut...")

    val a: Int = 5
    val b: Int = 2
    var max: Int

    if (a > b) {
        max = a
    } else {
        max = b
    }

    println("Max: $max")

    var myVar: Int = 0

    if (myVar == 0) {
        myVar = 1
    } else if (myVar == 1) {
        myVar = 0
    } else {
        myVar = -1
    }

    println("Nilai myVar: $myVar")

    print("Masukkan angka: ")
    val intNumber = readLine()!!.toInt()

    if (intNumber > 5)
        println("Lebih dari 5!")

    println("Terima kasih")
}