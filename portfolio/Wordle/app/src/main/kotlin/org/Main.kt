package org
fun main(){
    var word:String
    var target=pickRandomWord(readWordList("target.txt"))
    for (n in 1..10){
        word=obtainGuess(n)
        if (isValid(word)){
            var final_check=evaluateGuess(word,target)
            displayGuess(word,final_check)
        }
        else{
            println("please try it again:")
        }
    }
}