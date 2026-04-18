fun main(args: Array<String>) {

    println("Break & Continue:")

    for (x in 1..10) {
        if (x == 7) break
        if (x == 3) continue
        print("$x ")
    }
}