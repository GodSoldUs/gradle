package org.example

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class  FizzBuzzTest{
    @Test
    fun testNormal(){
        assertEquals("1", convert(1))
        assertEquals("2", convert(2))
    }

    @Test
    fun testFizz(){
        assertEquals("Fizz", convert(3))
        assertEquals("Fizz", convert(6))
    }

    @Test
    fun testBuzz(){
        assertEquals("Buzz", convert(5))
        assertEquals("Buzz", convert(10))
    }

    @Test
    fun testFizzBuzz(){
        assertEquals("FizzBuzz", convert(15))
    }
}