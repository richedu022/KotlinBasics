package za.ac.rmtoko.kotlinfundamentals

// RangeTo Statement
// var myCharRange = 'a'.rangeTo(other: 'z')
                   // or
// var myCharRange = 'a'..'z' // Use two dots to create a range of values instead of the RangeTo method.
// var myChar = 'k' in myCharRange // Use the in keyword to check if a value is in a range.

// The RangeTo Method is used to create a range of values.
// Used for easy identification of characters within a specified range.

fun main(args: Array<String>)
{
    var myCharRange = 'a'.rangeTo('j')
    var myChar = 'k' in myCharRange
    println("MyCharRange has k:  + myChar")
}