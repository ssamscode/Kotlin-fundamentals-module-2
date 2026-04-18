fun main(args: Array<String>) {
    val arrayList = arrayListOf(1, 2, 3)

    print("Isi awal: ")
    for (item in arrayList) {
        print("$item ")
    }

    println()

    arrayList += 9
    println("Tambah 9: $arrayList")

    arrayList.reverse()
    println("Reverse: $arrayList")

    arrayList -= 1
    println("Hapus 1: $arrayList")

    arrayList += (1..5)
    println("Tambah range: $arrayList")
}