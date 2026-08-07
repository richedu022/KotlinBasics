package za.ac.rmtoko.kotlinfundamentals

/* Some useful shortcuts| Code completion
    type main then tab to create main function
    type sout for println()

 */

/*      length() returns the length of a string.
        equals(Object another) compares the string with
        the specified string and if both matches returns true else false

        isEmpty() returns true if the string is empty (i.e. has zero length) else false

        plus("...") concatenates the string "..." with the specified string

        lowercase() returns the string in lowercase

        uppercase() returns the string in uppercase

        trim() removes the leading and trailing whitespaces at the beginning and end of the string
     */



fun main(args: Array<String>)
{
    var s : String = "Kotlin is funny"

    println(s)

    var a: String = "Hello Kotlin"
    var b:String = "Language"
    println(a)
    println(a+b) // String concatenation. Notice there is no space btn the two words
    println(a+ " " + b) // String concatenation. Notice there is no space btn the two words

    //  println("$a $b") // AlternativeString concatenation. Notice there is no space btn the two words

    var age: Int = 26

    //println("Your age is = " + age)

    println("Your age is = $age")

    var x:String = "Kotlin"
    var i:Int = x.length

    println("length of Kotlin = $i")

    var y:Boolean = x.equals("Java") //Comparing two strings using the equals method

    println("x equals Java = $y")

    //Empty method
    var z:Boolean = x.isEmpty()
    println("x equals Java = $y")

    println(x.isEmpty()) // Alternative way to check if string is empty

    //Can you concantenate two string variables using the plus method? Give it a shot

















    println(x.plus(" Language"))


    //Try the Lowercase and Uppercase methods


    println(x.lowercase())

    println("*************************************")
    println(x.uppercase())















    // What is the user accidentally enters a space before say the username
    var t:String = "   Android    "
    println(x + t)  //Printed with spaces
    println(x + t.trim())   //Printed without spaces - trim method at play.



}