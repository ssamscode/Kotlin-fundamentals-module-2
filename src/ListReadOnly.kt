class Person(var name: String, var age: Int)

fun main(args: Array<String>) {
    val numbers = listOf("one", "two", "three", "four")

    println("Jumlah elemen: ${numbers.size}")
    println("Elemen ke-3: ${numbers[2]}")
    println("Index dari 'two': ${numbers.indexOf("two")}")

    val bob = Person("Bob", 31)
    val people = listOf(Person("Adam", 20), bob, bob)
    val people2 = listOf(Person("Adam", 20), Person("Bob", 31), bob)

    println(people == people2)

    bob.age = 32
    println(people == people2)
}