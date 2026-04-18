fun main(args: Array<String>) {

    var x = 0
    println("While Loop:")

    while (x <= 10) {
        print("$x ")
        x++
    }

    println("\n")

    var y = 0
    println("Do-While Loop:")

    do {
        y += 10
        println("Nilai y: $y")
    } while (y <= 50)
}