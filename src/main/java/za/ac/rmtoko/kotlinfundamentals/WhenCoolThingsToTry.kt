package za.ac.rmtoko.kotlinfundamentals

fun main(args: Array<String>)
{
    // 1. when can return an entire message
    /*
        when can produce the message itself
     */
    print("I know I already asked, but humour me... enter your age again: ")
    val currentAge = readLine()!!.toInt()

    val message = when {
        currentAge < 13 -> "Child... snacks are still tax free!"
        currentAge < 20 -> "Teenager... emotions.exe has stopped responding!"
        else -> "Adult... congratulations, you have unlocked bills!"
    }

    println(message)

    /*
        Notice how the when did not print anything. It created a value.
     */


    // when can return different data types
    /*
        The following example demonstrates two Kotlin concepts working together:
            1. Type inference: Kotlin works out the type of result.
            2. when as an expression: when produces the value that gets assigned to result.

            Notice how when is not restricted to returning a character such as 'A'.
            It can return whatever value the branch produces.
     */
    print("Enter a number from 1 to 3: ")
    val value = readLine()!!.toInt()

    val result = when (value) {
        1 -> "You chose ONE"          // String
        2 -> 100                      // Int
        3 -> true                     // Boolean
        else -> "I don't know that number"  // String
    }

    println("The result is: $result")

    println(result)

    // 3. The really cool one: when can use calculations
    /*
        The when is not matching a value such as 1, 2, or 3.
        It is evaluating a condition.
     */

    print("Enter a number and I will tell you if it is even or odd: ")
    val number = readLine()!!.toInt()

    val answer = when
    {
        number % 2 == 0 -> "Even"
        else -> "Odd"
    }

    println("That number is $answer")


    // 4. Can we use when to decide what happens when someone presses a key?
    // Write a short program that demonstrates the WASD idea.

}
