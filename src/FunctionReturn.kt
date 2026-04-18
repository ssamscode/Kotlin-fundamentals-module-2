fun main(args: Array<String>) {

    val list = listOf(1,2,3,4,5)
    println("Total: ${jumlah(list)}")
}

fun jumlah(values: List<Int>): Int {
    var total = 0
    for (i in values) total += i
    return total
}