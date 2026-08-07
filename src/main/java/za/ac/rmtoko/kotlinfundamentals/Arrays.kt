package za.ac.rmtoko.kotlinfundamentals

//Arrays Data Types. Arrays are objects that hold multiple data of the same type together

//Array is a collection of items of the same type.

fun main(args: Array<String>)
{
    var age = arrayOf(12, 13, 14, 15)
    println("First element of the array is = " + age[0])
    println("Second element of the array is = " + age.get(1)) //Alt. use the get method. Returns the array element at the given index, same thing
    println("Third element of the array is = " + age[2])
    println("Fourth element of the array is = " + age[3])

    var cars = arrayOf("Volvo", "BMW", "Ford", "Mazda")
    println("*****************************************************")
    println("First element of the array is = " + cars[0])
    println("Second element of the array is = " + cars.get(1)) //Alt. use the get method, same thing
    println("Third element of the array is = " + cars[2])
    println("Fourth element of the array is = " + cars[3])

    //Setting/changing array elements
    cars.set(2, "Opel")
    println("*****************************************************")
    println("First element of the array is = " + cars[0])
    println("Second element of the array is = " + cars.get(1)) //Alt. use the get method, same thing
    println("Third element of the array is = " + cars[2])
    println("Fourth element of the array is = " + cars[3])
    println("*****************************************************")
    cars[2] = "Tata" //Alt. Replace set call with indexing operator
    println("*****************************************************")
    println("First element of the array is = " + cars[0])
    println("Second element of the array is = " + cars.get(1)) //Alt. use the get method, same thing
    println("Third element of the array is = " + cars[2])
    println("Fourth element of the array is = " + cars[3])

    //Finding the size of the array
    println("Size of the car array is = " + cars.size)

    // The elements of arrays can be of different datatypes

    var carsAndAge = arrayOf("Volvo", 12, "BMW", 13, "Ford", 14, "Mazda", 15)
    println("*****************************************************")
    println("First element of the array is = " + carsAndAge[0])
    println("Second element of the array is = " + carsAndAge.get(1)) //Alt. use the get method, same thing
    println("Third element of the array is = " + carsAndAge[2])
    println("Fourth element of the array is = " + carsAndAge[3])
    //println("Fifth element of the array is = " + carsAndAge[4])

    //To this end, when we created an array, we have determined its elements from the array from the beginning
    //Can we add an element to an array that already exists?


















    //Yes it is possible, array lists.
}