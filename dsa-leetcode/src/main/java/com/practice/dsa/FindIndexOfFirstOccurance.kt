/*Given two strings needle and haystack, 
return the index of the first occurrence of needle in haystack, 
or -1 if needle is not part of haystack.*/

fun findIndexOfFirstOccurence() {
    val haystack = "sabutsad"       //sadbutsad , leetcoded
    val needle = "sad"              //sad , leeto

    var foundIndex = -1

    for (i in 0..haystack.length - needle.length) {

        var j = 0

        while (
            j < needle.length &&
            haystack[i + j] == needle[j]
        ) {
            j++
        }

        if (j == needle.length) {
            foundIndex = i
            break
        }
    }

    println(foundIndex)
}