package za.ac.rmtoko.kotlinfundamentals

/*
    Operator precedence in Kotlin
    *****************************
    Order of precedence is as follows:
    1. ()               (Parentheses)
    2. ! ++ -- + -      (Unary operators)
    3. * / %            (Multiplication, division and modulus)
    4. + -              (Addition and subtraction)
    5. > >= < <=        (Relational operators)
    6. == !=            (Equality operators)
    7. &&               (Logical AND)
    8. ||               (Logical OR)
    9. = += -= *= /= %=  (Assignment operators)

 */

fun main(args: Array<String>)
{
    var result = 5 + 2 * 4
    println("Result = $result")

    result = (5 + 2) * 4
    println("Result = $result")

    var x:Int = 8
    var y:Int = 4
    var z:Int = 2
    var sum:Int = 0

    sum = x + --y + --z
    println("Sum = $sum")
}