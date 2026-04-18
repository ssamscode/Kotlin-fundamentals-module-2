fun main(args: Array<String>) {

    val simpsonsA = arrayOf("Homer", "Marge", "Bart", "Lisa", "Meggie")
    simpsonsA.sort()
    for (simpson in simpsonsA) {
        print("$simpson ")
    }
    print('\n')

    val simpsonsB = arrayOf("Homer", "Marge", "Bart", "Lisa", "Meggie")
    val simpsons_sorted = simpsonsB.sortedArray()
    for (simpson in simpsons_sorted) {
        print("$simpson ")
    }
    print('\n')

    val simpsonsC = arrayOf("Homer", "Marge", "Bart", "Lisa", "Meggie")
    simpsonsC.sort()
    simpsonsC.reverse()
    for (simpson in simpsonsC) {
        print("$simpson ")
    }
    print('\n')

    val simpsonsD = arrayOf("Homer", "Marge", "Bart", "Lisa", "Meggie")
    val simpson = "Lisa"
    val position = simpsonsD.indexOf(simpson)

    if (position != -1) {
        println("Yeah, that's my number ${position + 1} Simpson!")
    } else {
        println("Hey that's not Simpson!")
    }

    val simpsonsE = arrayOf("Homer", "Marge", "Bart", "Lisa", "Meggie")
    println("size: ${simpsonsE.size}")
    println("Min: ${simpsonsE.minOrNull()}")
    println("Max: ${simpsonsE.maxOrNull()}")
    println("First: ${simpsonsE.first()}")
    println("Last: ${simpsonsE.last()}")
    println(simpsonsE.contains("Marge"))
}