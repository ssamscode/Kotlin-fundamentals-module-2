fun main(args: Array<String>) {

    println("Tabel perkalian sederhana:")

    for (i in 1..10) {
        print("$i ")
    }
    println()

    for (i in 1..10) {
        print("${i * 2} ")
    }
    println()

    for (i in 1..10) {
        print("${i * 3} ")
    }
    println()

    println("\nTabel perkalian (nested loop):")

    for (i in 1..10) {
        for (j in 1..10) {
            print("${i * j} ")
        }
        println()
    }
}