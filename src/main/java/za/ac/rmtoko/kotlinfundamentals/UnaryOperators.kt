package za.ac.rmtoko.kotlinfundamentals

/* Unary require only one operand. Examples are ++ and --, inverting the value of a boolean
        + Unary plus operator returns the positive value of a number.
        - Unary minus operator returns the negative value of a number.- negates a value. Deliberately converts a negative number to a positive
        ++ Increment operator increases the value of a variable by 1.
        -- Decrement operator decreases the value of a variable by 1.
        ! Boolean NOT operator inverts the value of a boolean.
        number++ Postfix increment operator increases the value of a variable by 1 and returns the original value.
        number-- Postfix decrement operator decreases the value of a variable by 1 and returns the original value.
        ++number Prefix increment operator increases the value of a variable by 1 and returns the new value.
        --number Prefix decrement operator decreases the value of a variable by 1 and returns the new value.
        +number Unary plus operator returns the positive value of a number.
        -number Unary minus operator returns the negative value of a number.

     */

fun main(args: Array<String>)
{
    var number:Double = 12.5
    var isCheck:Boolean = true

    println("+number = " + +number)
    println("-number = " + -number)
    println("!isCheck = " + !isCheck)
    println("++number = " + ++number)
    println("--number = " + --number)
    println("!isCheck = " + !isCheck)
    println("number-- = " + number--)
    println("number = " + number)
    println("number++ = " + number++)
    println("number = " + number)
    println("number-- = " + number--)

}

