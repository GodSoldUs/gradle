package org.example

import assertk.assertThat
import assertk.assertions.isEqualTo
import org.testng.annotations.Test


class  FizzBuzzTest{
    @Test
    fun testNormal(){
        assertThat(convert(1)).isEqualTo("1")
        assertThat(convert(2)).isEqualTo("2")

    }

    @Test
    fun testFizz(){
        assertThat(convert(3)).isEqualTo("Fizz")
    }

    @Test
    fun testBuzz(){
        assertThat(convert(5)).isEqualTo("Buzz")
    }

    @Test
    fun testFizzBuzz(){
        assertThat(convert(15)).isEqualTo("FizzBuzz")
    }
}