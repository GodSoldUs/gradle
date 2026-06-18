package org.example

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

fun main() {
    for (i in 1 .. 100) {
        println(convert(i))
    }
}


fun convert(fizzBuzz: Int): String {
    if (fizzBuzz % 15 == 0) return "FizzBuzz"
    if (fizzBuzz % 5 == 0) return "Buzz"
    if (fizzBuzz % 3 == 0) return "Fizz"

    return fizzBuzz.toString()
}