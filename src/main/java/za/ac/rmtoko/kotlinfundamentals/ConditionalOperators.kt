package za.ac.rmtoko.kotlinfundamentals

/*
    Conditional operators are used to compare two values.
    && Conditional AND operator
    || Conditional OR operator
    ! Conditional NOT operator
 */

fun main(args: Array<String>)
{
    var number1: Int = 6
    var number2: Int = 5
    var number3: Int = 10

    //var result:Boolean = false

    //Conditional AND operator
    var result: Boolean = (number1 > number2) && (number1 > number3)
    println("Result of AND operator = $result")

    //Conditional OR operator
    result = (number1 > number2) || (number1 > number3)
    println("Result of OR operator = $result")

    //Conditional NOT operator
    result = !(number1 > number2)
    println("Result of NOT operator = $result")
}