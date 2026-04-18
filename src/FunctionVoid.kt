fun main(args: Array<String>) {
    tampilkan("RPL", 3)
}

fun tampilkan(msg: String, count: Int) {
    var i = 1
    while (i <= count) {
        println("$msg $i")
        i++
    }
}