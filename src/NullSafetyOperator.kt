fun main(args: Array<String>) {

    var maybeNumber: Int? = 15
    println(maybeNumber!! * 2)

    maybeNumber = null

    // Ini akan error (sesuai modul)
    println(maybeNumber!! * 2)
}