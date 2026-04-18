fun main(args: Array<String>) {

    for (i in 1..10) {
        print("$i ")
    }

    println()

    val arrInt = arrayOf(1, 2, 3, 4)
    for (i in arrInt) {
        println("Isi array: $i")
    }

    println()

    val listInt = listOf(1, 22, 83, 4)
    for ((index, value) in listInt.withIndex()) {
        println("Index $index = $value")
    }
}