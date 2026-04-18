fun main(args: Array<String>) {

    connect()
    println()
    connect("localhost", "admin")
}

fun connect(host: String = "127.0.0.1",
            user: String = "root",
            pass: String = "123") {

    println("Host: $host")
    println("User: $user")
    println("Pass: $pass")
}