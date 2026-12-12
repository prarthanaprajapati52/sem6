import java.util.Scanner

fun main() {
    val sc = Scanner(System.`in`)

    print("Enter first number: ")
    val a = sc.nextInt()

    print("Enter second number: ")
    val b = sc.nextInt()

    print("Enter third number: ")
    val c = sc.nextInt()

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

    sc.close()
}
