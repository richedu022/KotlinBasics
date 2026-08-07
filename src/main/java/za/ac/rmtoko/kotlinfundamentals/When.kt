package za.ac.rmtoko.kotlinfundamentals

// When statement
/*
    The when statement is used to select one of many code blocks to be executed.
    Kotlin's when statement is conceptually similar to C#'s switch statement.
    Key differences:
    1. Does not require the break statement. There is no risk of breaking out of the switch block (unlike C# where there is a risk of accidentally falling through to the next case/block).
    2. Can be used either as an expression or as a statement. (unlike C# where it is only used as a statement although modern C# programs use switch as an expression).
    3. Multiple values in one branch can be separated by a comma.
    4. Supports range and set values.
    5. Can be used without an argument.You can omit the argument entirely and use a when without any arguments
    6. Can use arbitrary expressions (not only constants) as branch conditions. You can omit the argument entirely and use boolean expressions to determine the branch. This behaves like a more readable if-else chain.

    When used as an expression, the value of the first matching branch becomes the value of the overall expression.

 */

fun main(args: Array<String>)
{
    // 1. Basic when statement | Can Match a Single value
    print("Please enter a day of the week: ")

    var dayNumber: Int = readLine()!!.toInt()
    var day: String = ""

    when (dayNumber)
    {
        1 -> day = "Monday" // -> is known as a lambda operator or arrow operator. It separates the key and the value (i.e., it separates the condition from the action/result
        2 -> day = "Tuesday"
        3 -> day = "Wednesday"
        4 -> day = "Thursday"
        5 -> day = "Friday"
        6 -> day = "Saturday"
        7 -> day = "Sunday"
        else -> day = "Invalid day choice"
    }
    println("Today is $day")



    // 2. Can match Multiple Values
    /*
        Multiple values can share the same branch
     */

    print("Enter a day number (1 to 7): ")
    val selectedDay: Int = readLine()!!.toInt()

    when (selectedDay) {
        1, 2, 3, 4, 5 -> println("Weekday")
        6, 7 -> println("Weekend")
        else -> println("Invalid day")
    }


    // 3. Can Match a Range of values

    print("Enter your age: ")

    var age: Int = readLine()!!.toInt()

    when (age)
    {
        in 0..12 -> println("Child")
        in 13..19 -> println("Teenager")
        else -> println("Adult")
    }




    // 4. when as a statement
    print("Please enter your Emeris module score: ")

    var scoreEmeris: Int = readLine()!!.toInt()

    /*
        Your editor shows the ≤ symbols, it is essentially helping you see what the Kotlin range means.
        For example line 54 means score >= 75 && score <= 100 (inclusive).
        Mathematically: 75 ≤ score ≤ 100

     */

    when(scoreEmeris)
    {
        in 75..100 -> println("Distinction")
        74 -> println("Condoned distinction")
        in 60..74 -> println("Credit")
        in 50..59 -> println("Pass")
        else -> println("Fail")
    }



    // 5. Can return a value version
    print("Please enter your score: ")

    var score: Int = readLine()!!.toInt()

    /* The when is producing a value, which is then stored in the grade variable.
       This is called a when expression. For example, if score = 60, Kotlin
       evaluates line 77, when(score). It finds the first branch that matches, i.e., line 60, So,
       the 'when' expression returns 'B' to the grade variable.

       Note: val tells Kotlin: "I am creating a variable whose value cannot be reassigned."
       So, val grade = "A" means grade contains 'A', you cannot later do: grade = "B"
     */

    val grade = when(score)
    {
        in 75..100 -> 'A'
        in 60..74 -> 'B'
        in 50..59 -> 'C'
        in 40..49 -> 'D'
        in 30..39 -> 'E'
        else -> 'F'
    }
    println("Your grade is $grade")

    /*
        Note:
        Statement: tells the computer to do something.
        Expression: produces a value.
     */


    // 6. Can Use Conditions Directly
    /*
        Unlike the previous examples, when does not need a value to test.
        It can simply check whether each condition is true.

        when (value) asks "Which one matches?"
        when without a value asks "Which condition is true?"

        In the example below: when without a value asks "Which condition is true?"
        There is no value being tested. Instead, Kotlin simply checks the conditions
        from top to bottom:
            Is age < 13?
                ↓ No
            Is age < 20?
                ↓ No
            Otherwise

        In C# you would write:
        if (age < 13)
        {
            Console.WriteLine("Child");
        }
        else if (age < 20)
        {
            Console.WriteLine("Teenager");
        }
        else
        {
            Console.WriteLine("Adult");
        }

     */

    print("I know I already asked, but humour me... enter your age again: ")
    val currentAge = readLine()!!.toInt()

    when
    {
        currentAge < 13 -> println("Child... snacks are still tax free!")
        currentAge < 20 -> println("Teenager... emotions.exe has stopped responding!")
        else -> println("Adult... congratulations, you have unlocked bills!")
    }


    // 7. Can Perform Multiple Actions in a Branch

    print("Choose your action: ")
    val choice = readLine()!!.toInt()

    when (choice) {
        1 -> {
            val points = 10
            println("You earned $points points!")
        }

        2 -> {
            val points = 20
            val bonus = 5
            val total = points + bonus

            println("Points earned: $points")
            println("Bonus: $bonus")
            println("Total: $total")
        }

        3 -> {
            val points = 30
            val bonus = 10
            val multiplier = 2
            val total = (points + bonus) * multiplier

            println("Points earned: $points")
            println("Bonus: $bonus")
            println("Multiplier: $multiplier")
            println("Total: $total")
        }

        else -> println("Invalid action.")
    }
}
