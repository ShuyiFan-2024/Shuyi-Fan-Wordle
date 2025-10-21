package org

import org.junit.jupiter.api.Test 
import org.junit.jupiter.api.Assertions.*

class Function_neededtest

    @Test
    fun testisValid(){
        assertTrue(isValid("mango"))
        assertFalse(isValid("dfhkdhkvksdvjnks"))
    }

    @Test
    fun testreadWordList(){
        var file_name = "test.txt"
        var a = readWordList(file_name)
        assertEquals(a,listOf("hello","found","world"))
    }

    @Test
    fun testpickRandomWord(){
        val chosen_word =mutableListOf("apple","mango","lemmon","peach","grape")
        val result = pickRandomWord(chosen_word)
        assertTrue(result in chosen_word)
    }

    @Test
    fun testevaluateGuess(){
        val guess = "appll"
        val target = "apple"
        val expected = listOf(1,1,1,1,0)
        val actual = evaluateGuess(guess,target)
        assertEquals(expected,actual)
    }