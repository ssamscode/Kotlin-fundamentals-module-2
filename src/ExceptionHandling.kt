fun main(args: Array<String>) {

    try {
        val v: String = "RPL"
        val number = v.toInt()
        println(number)
    } catch (e: Exception) {
        println("Terjadi error: ${e.message}")
    } finally {
        println("Selesai")
    }
}