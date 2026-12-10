/*
You are given two integer arrays nums1 and nums2, sorted in non-decreasing order, 
and two integers m and n, representing the number of elements in nums1 and nums2 respectively.

Merge nums1 and nums2 into a single array sorted in non-decreasing order.
*/

fun mergeSortedArray() {
    val nums1 = intArrayOf(0)
    val m = 0
    val nums2 = intArrayOf(1)
    val n = 0
    
    System.out.println(nums1.contentToString())
    System.out.println(nums2.contentToString())
    
    var i = m 
    var j = 0
    while(i < nums1.size){
        nums1[i] = nums2[j]
        i++
        j++
    }
    nums1.sort()
    System.out.println(nums1.contentToString())
    
}