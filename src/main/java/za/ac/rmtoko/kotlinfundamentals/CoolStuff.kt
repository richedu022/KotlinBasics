package za.ac.rmtoko.kotlinfundamentals

/*
    Shortcuts:
    type main then tab to create main function
    type maina
    type sout for println()

    print() Prints the specified message to the standard output.
    println() Prints the specified message to the standard output and appends a line separator.


Why two versions of main
fun main() reduces boilerplate code but cannot take/access command-line arguments. Common uses include debugging and testing.
fun main(args: Array<String>) is the recommended version because
  >> it is more flexible and can take command line arguments.
  >> command line arguments are stored in the args array.
  >>Example of command line arguments: kotlin programName argument1 argument2 such as
  >> java -jar MyApp.jar --verbose --user=admin
  (Inside your Kotlin program, args[0] will equal "--verbose" and args[1] will equal "--user=admin")
    >> kotlin programName --verbose --user=admin
    (Inside your Kotlin program, args[0] will equal "--verbose" and args[1] will equal "--user=admin")


//
fun main()
{

}

fun main(args: Array<String>)
{

}


 */