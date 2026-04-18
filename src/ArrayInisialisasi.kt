fun main(args: Array<String>) {
    // Array dengan inisialisasi
    val asc = Array(5) { i -> (i * i).toString() }

    asc.forEach {
        println(it)
    }
}