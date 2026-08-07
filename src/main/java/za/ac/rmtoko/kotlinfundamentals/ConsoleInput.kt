package za.ac.rmtoko.kotlinfundamentals

// Getting Data from the user using the ReadLine() Function
// var name:String? = readLine()
// The question mark means that the variable can be null, in other words may or my not contain data
// The question mark means that we can prevent the program from crashing if the user enters nothing
                            // or
// var name:String = readLine()!! // The exclamation mark means that the variable cannot be null.

// var age: Int = readLine()!!.toInt() // The exclamation mark means that the variable cannot be null.
// .The toInt() method converts the string to an integer.

fun main(args: Array<String>)
{
    print("What is your name?: ")

    var name:String? = readLine()

    println("How old are you? ")

    var age:Int = readLine()!!.toInt()

    println("Hello $name, you are $age years old.")
}

