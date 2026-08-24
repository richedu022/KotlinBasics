package za.ac.rmtoko.kotlinfundamentals

// Getting Data from the user user has 3 options:
//     - readLine()
//     - readln()
//     - readlnOrNull()

// readLine() is considered deprecated and shouldn't be used, but still works
// var name: String? = readLine()
// The question mark means that the variable can be null, in other words may or my not contain data
// The question mark means that we can prevent the program from crashing if the user enters nothing
// or
// var name:String = readLine()!! // The exclamation mark means that the variable cannot be null.

// var age: Int = readLine()!!.toInt() // The exclamation mark means that the variable cannot be
// null.
// .The toInt() method converts the string to an integer.

// readln() is current, but if reading from a file it will create an error when reaching the end of
// a file
// and trying to read it again
// var name: String = readln()
// var age: Int = readln().toInt()

// readlnOrNull() is the current equivalent of readLine(), if it reaches the end of the file and is
// called again it will return null rather than create an error
// var name: String? = readlnOrNull()
// var age: Int = readlnOrNull()!!.toInt()

fun main(args: Array<String>) {
    // Using readLine()
    print("What is your name?: ")
    var name: String? = readLine()

    print("How old are you? ")
    var age: Int = readLine()!!.toInt()

    println("Hello $name, you are $age years old.")

    // Using readln()
    print("What is your name?: ")
    var name2: String = readln()

    print("How old are you? ")
    var age2: Int = readln().toInt()

    println("Hello $name2, you are $age years old.")

    // Using readlnOrNull()
    print("What is your name?: ")
    var name3: String? = readlnOrNull()

    print("How old are you? ")
    var age3: Int = readlnOrNull()!!.toInt()

    println("Hello $name3, you are $age3 years old.")
}
