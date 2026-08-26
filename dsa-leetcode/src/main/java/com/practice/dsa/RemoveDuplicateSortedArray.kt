package com.practice.dsa
/* 
Given an integer array nums sorted in non-decreasing order, remove the duplicates in-place such that each unique element appears only once. The relative order of the elements should be kept the same.
Consider the number of unique elements in nums to be k​​​​​​​​​​​​​​. After removing duplicates, return the number of unique elements k.
The first k elements of nums should contain the unique numbers in sorted order. The remaining elements beyond index k - 1 can be ignored.
*/

fun removeDuplicates(nums: IntArray): Int {
    nums = [1,1,2]

    var nums = intArrayOf(1, 1, 2)
    val filterNums = nums.distinct()

    val k = filterNums.size

    for (i in filterNums.indices) {
        nums[i] = filterNums[i]		//assigning actual number required and leaving rest as is
    }
        
    for (i in k until nums.size){
        nums[i] = 0 				//Updated version : Incase I want to replace the rest with 0 
    }

    println(k)
    println(nums.contentToString())
}