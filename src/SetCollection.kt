fun main() {
    val numbers = setOf(1, 2, 3, 4)

    println("Jumlah elemen: ${numbers.size}")

    if (numbers.contains(1)) {
        println("1 ada di dalam set")
    }

    val numbersBackwards = setOf(4, 3, 2, 1)
    println("Set sama: ${numbers == numbersBackwards}")

    println(numbers.first() == numbersBackwards.first())
    println(numbers.first() == numbersBackwards.last())

    val strings = hashSetOf("a", "b", "c", "c")
    println("Isi hashSet: $strings")
}