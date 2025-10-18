package org
import java.io.File
import kotlin.random.Random

fun isValid(word: String): Boolean{
    if (word.length==5){
        return true
    }
    else{
        println("please enter a valid word!")
        return false
    }
}

fun readWordList(fileName: String): MutableList<String>{
    var copy_file = File(fileName).readLines().toMutableList()
    return copy_file
}

fun pickRandomWord(words: MutableList<String>): String{
    var chosen_word = words.random()
    return chosen_word
}

fun obtainGuess(attempt: Int): String{
    println("this is your attrmpt${attempt}:")
    var guess_word = readln()
    return guess_word
}

fun evaluateGuess(guess: String, target: String): List<Int> = buildList{
    var a = guess.toList() 
    var b = target.toList()
    for (n in 0..4){
        if(a[n] == b[n]){
            add(1)
        }
        else{
            add(0)
        }
    }
}

fun displayGuess(guess: String, matches: List<Int>){
    var guess_list=guess.toList()
    for (n in 0..4){
        if (matches[n]==0){
            print("?")
        }
        else {
            print(guess_list[n])
        }
    }
    println("")
}