fun main() {

    val numbersMap = mapOf(
        "key1" to 1,
        "key2" to 2,
        "key3" to 3,
        "key4" to 1
    )

    println("Keys: ${numbersMap.keys}")
    println("Values: ${numbersMap.values}")

    if ("key2" in numbersMap) {
        println("Value key2: ${numbersMap["key2"]}")
    }

    if (1 in numbersMap.values) {
        println("Value 1 ada di map")
    }

    val anotherMap = mapOf(
        "key2" to 2,
        "key1" to 1,
        "key4" to 1,
        "key3" to 3
    )

    println("Map sama: ${numbersMap == anotherMap}")

    val mutableMap = mutableMapOf("one" to 1, "two" to 2)
    mutableMap["three"] = 3
    mutableMap["one"] = 11

    println(mutableMap)

    val readWriteMap = hashMapOf("foo" to 1, "bar" to 2)
    println(readWriteMap["foo"])
}