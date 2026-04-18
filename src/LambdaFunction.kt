fun main(args: Array<String>) {

    val lambda: (String) -> Unit = { s ->
        println(s)
    }

    val text = "Halo Kotlin"
    lambda(text)

    tampil(text, lambda)
}

fun tampil(a: String, action: (String) -> Unit) {
    print("Output: ")
    action(a)
}