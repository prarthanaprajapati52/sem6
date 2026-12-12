import java.util.Scanner

fun main() {
    val sc = Scanner(System.`in`)

    print("Enter first number: ")
    val num1 = sc.nextDouble()

    print("Enter second number: ")
    val num2 = sc.nextDouble()

    println("\nChoose an operator:")
    println("+ : Addition")
    println("- : Subtraction")
    println("* : Multiplication")
    println("/ : Division")

    print("Enter operator: ")
    val operator = sc.next()

    when (operator) {
        "+" -> println("Addition = ${num1 + num2}")

        "-" -> println("Subtraction = ${num1 - num2}")

        "*" -> println("Multiplication = ${num1 * num2}")

        "/" -> {
            if (num2 != 0.0) {
                println("Division = ${num1 / num2}")
            } else {
                println("Cannot divide by zero")
            }
        }

        else -> println("Invalid Operator")
    }

    sc.close()
}
