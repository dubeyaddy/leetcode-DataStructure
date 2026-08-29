/*You are given a large integer represented as an integer array digits, 
where each digits[i] is the ith digit of the integer. 
The digits are ordered from most significant to least significant in left-to-right order. 
The large integer does not contain any leading 0's.

Increment the large integer by one and return the resulting array of digits.*/

fun plusOne(){

    val digits = intArrayOf(1,2,3)
    for (i in digits.size - 1 downTo 0) {

        if (digits[i] < 9) {
            digits[i]++
            return digits
        }

        digits[i] = 0
    }

    // If we reach here, all digits were 9
    val result = IntArray(digits.size + 1)
    result[0] = 1

    println (result.contentToString())

}