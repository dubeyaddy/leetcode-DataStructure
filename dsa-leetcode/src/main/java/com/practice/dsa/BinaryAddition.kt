/*Given two binary strings a and b, return their sum as a binary string.*/

fun binaryAddition(){  //self created not the best method to solve
    val a = "1"
    val b = "111"

    var aList = a.toMutableList()
    var bList = b.toMutableList()
    val resultList = mutableListOf<Int>()

    var carry = 0

    if (bList.size > aList.size){
        var tempList = aList
        aList = bList
        bList = tempList
    }
    // Make both lists the same size
    while (bList.size < aList.size) {
        bList.add(0, '0')
    }

    for (i in aList.size - 1 downTo 0) {

        val temp1 = aList[i].digitToInt()
        val temp2 = bList[i].digitToInt()

        val result = binaryAddition(temp1, temp2, carry)

        resultList.add(0, result.first)

        carry = result.second
        if (i == 0 && carry == 1) {
            resultList.add(0, 1)
        }
    }
    carry = 0
    var resultString = ""
    for(i in 0..resultList.size-1){
        resultString = resultString + resultList[i]
    }
    println (resultString)
}

fun binaryAddition(
    value1: Int,
    value2: Int,
    carry: Int
): Pair<Int, Int> {

    if (value1 == 0 && value2 == 0 && carry == 0) return Pair(0, 0)
    if (value1 == 0 && value2 == 0 && carry == 1) return Pair(1, 0)

    if (value1 == 0 && value2 == 1 && carry == 0) return Pair(1, 0)
    if (value1 == 0 && value2 == 1 && carry == 1) return Pair(0, 1)

    if (value1 == 1 && value2 == 0 && carry == 0) return Pair(1, 0)
    if (value1 == 1 && value2 == 0 && carry == 1) return Pair(0, 1)

    if (value1 == 1 && value2 == 1 && carry == 0) return Pair(0, 1)
    if (value1 == 1 && value2 == 1 && carry == 1) return Pair(1, 1)

    return Pair(0, 0)
}