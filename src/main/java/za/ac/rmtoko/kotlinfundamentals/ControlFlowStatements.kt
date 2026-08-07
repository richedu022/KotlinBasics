package za.ac.rmtoko.kotlinfundamentals

fun main(args: Array<String>)
{
    /*
       if Statement is used to check a condition.
       If the condition is true, the code inside the if block will be executed.

       if-else Statement is used to check a condition.
       If the condition is true, the code inside the if block will be executed.
       If the condition is false, the code inside the else block will be executed.
     */

    print("Enter a number: ")

    var number:Int = readLine()!!.toInt()
    if (number % 2 == 0 )
    {
        println("$number is odd")
    }
    else
    {
        println("$number is even")
    }


    /*
        if-else-f ladder statement is used to check multiple conditions.
        If the condition is true, the code inside the if block will be executed.
        If the condition is false, the code inside the else block will be executed.
        If none of the conditions are true, the code inside the else if block will be executed.
        If none of the conditions are true, the code inside the else block will be executed.

     */

    print("Enter a your age: ")

    var yourAge:Int = readLine()!!.toInt()
    if (yourAge < 13)
    {
        println("You are a kid")
    }
    else if (yourAge < 18)
    {
        println("You are a teenager")
    }
    else if (yourAge < 25)
    {
        println("You are a young adult")
    }
    else if (yourAge < 65)
    {
        println("You are an adult")
    }
    else
    {
        println("You are a senior")
    }

    /*
        when Statement is used to check a condition.
        If the condition is true, the code inside the when block will be executed.
        If the condition is false, the code inside the else block will be executed.

     */

    print("Please enter 3 numbers: ")
    var number1:Int = readLine()!!.toInt()
    var number2:Int = readLine()!!.toInt()
    var number3:Int = readLine()!!.toInt()

    var largestNumber: Int

    if (number1 > number2)
    {
        if (number1 > number3){
            largestNumber = number1
        }
        else{
            largestNumber = number3
        }
    }
    else
    {
        if(number2 > number3)
        {
            largestNumber = number2
        }
        else
        {
            largestNumber = number3
        }
    }
    println("The largest number is $largestNumber")

}