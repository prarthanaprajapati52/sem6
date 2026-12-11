fun main() {
    print("Enter first number: ")
    val a = readLine()!!.toInt()

    print("Enter second number: ")
    val b = readLine()!!.toInt()

    print("Enter third number: ")
    val c = readLine()!!.toInt()

    // Find Maximum using nested if
    val max = if (a > b) {
        if (a > c) a else c
    } else {
        if (b > c) b else c
    }

    // Find Minimum using nested if
    val min = if (a < b) {
        if (a < c) a else c
    } else {
        if (b < c) b else c
    }

    println("Maximum number = $max")
    println("Minimum number = $min")
}
