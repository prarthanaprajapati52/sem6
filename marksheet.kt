fun main() {
    print("Enter your percentage: ")
    val percentage = readLine()!!.toDouble()

    when {
        percentage >= 70 && percentage <= 100 ->
            println("Distinction")

        percentage >= 60 ->
            println("First Class")

        percentage >= 50 ->
            println("Second Class")

        percentage >= 35 ->
            println("Third Class")

        percentage >= 0 ->
            println("Fail")

        else ->
            println("Invalid Percentage")
    }
}
