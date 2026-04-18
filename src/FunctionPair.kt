fun main(args: Array<String>) {

    val (besar, kecil) = banding(5, 3)

    println("Besar: $besar")
    println("Kecil: $kecil")
}

fun banding(a: Int, b: Int): Pair<Int, Int> {
    return if (a > b) Pair(a, b) else Pair(b, a)
}