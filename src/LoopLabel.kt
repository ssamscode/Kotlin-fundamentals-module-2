fun main(args: Array<String>) {

    println("Label Loop:")

    myLabel@ for (x in 1..10) {
        if (x == 5) {
            println("Stop di $x")
            break@myLabel
        } else {
            println("Loop ke-$x")
            continue@myLabel
        }
    }
}