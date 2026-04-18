fun main(args: Array<String>) {

    var x: Int = 5

    when (x) {
        1 -> println("x = 1")
        2 -> println("x = 2")
        else -> println("bukan 1 atau 2")
    }

    x = 2

    when (x) {
        1, 2 -> println("x adalah 1 atau 2")
        else -> println("lainnya")
    }
}