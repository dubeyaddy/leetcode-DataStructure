package com.practice.dsa

/*Given an integer array nums and an integer val, remove all occurrences of val in nums in-place. The order of the elements may be changed. Then return the number of elements in nums which are not equal to val.

Consider the number of elements in nums which are not equal to val be k, to get accepted, you need to do the following things:

Change the array nums such that the first k elements of nums contain the elements which are not equal to val. The remaining elements of nums are not important as well as the size of nums.
Return k.
*/

fun main() {
    var nums = intArrayOf(3,2,2,3)
    val v = 3
    var filterNums = nums.toMutableList()
    
    for(i in filterNums.size - 1 downTo 0){
        if(filterNums[i] == v){
            filterNums.removeAt(i)
        }
    }

    val k = filterNums.size
    for (i in filterNums.indices) {
        nums[i] = filterNums[i]
    }
        

   	println(k)
    println(nums.contentToString())
    
}

/*Output 
2
[2, 2, 2, 3]
 */