package za.ac.rmtoko.kotlinfundamentals

/*
    var - mutable variable
    val - immutable variable
    const val - compile time constant
    const val PI:- a compile time constant. It exists before your program starts
    running, so Kotlin requires it to be declared in places that exist
    independently of a function.
 */


const val PI = 3.14159

fun main(args: Array<String>)
{
    // Remember | Every Kotlin application begins execution from the main() function.
    // When the program runs, Kotlin looks for this function and begins execution
    //Notice how Kotlin removes unnecessary syntax for e.g., no semi colo

    //var myNum: Int = 5               // Int | Here you explicitly tell kotlin that variable is an integer
    var myNum = 5               // Type inference | Kotlin infers that variable is an integer
    var myDoubleNum: Double = 5.99    // Double | Explicit types improve readabilty when the value itself does not clearly indicate the intended datatype
    var myLetter: Char = 'D'          // Char | Kotlin infers a char
    var myBoolean: Boolean = true     // Boolean
    var myText: String = "Hello"      // String

    val euler = "e" // immutable variable, exists only when the function is executing
    // Kotlin does not allow a local variable to be marked as constant.


    //myNum = 15
    println(myNum)
    println(myDoubleNum)
    println(myLetter)
    println(myBoolean)
    println(myText)

    // val larger = if (myNum > 15) myNum else 15

    println(PI)


    var a= 12
    var b = 13
    var c = a + b

    println(a+b)



}