/*Given a string s consisting of words and spaces, 
return the length of the last word in the string.

A word is a maximal substring consisting of non-space characters only.*/

fun lengthOfLastWord() {
    val s = "luffy is still joyboy"
    
    //My logic with O(n)
    val sList = s.trim().split(" ")
    val lastWord = sList[sList.size - 1]
    println(lastWord.length)

    //shortcut for same
    println(s.trim.subStringAfterLast(" ").length)

}