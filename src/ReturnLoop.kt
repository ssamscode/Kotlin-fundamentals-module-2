fun main(args: Array<String>) {
    returnLoop()
}

fun returnLoop() {
    println("Return dalam loop:")

    for (x in 1..10) {
        if (x < 5) {
            print("${x - 1} ")
        } else {
            return
        }
        print("$x ")
    }

    println("Tidak akan tampil")
}