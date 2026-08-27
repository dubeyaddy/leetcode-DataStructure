/*Given a sorted array of distinct integers and a target value, 
return the index if the target is found. If not, 
return the index where it would be if it were inserted in order.*/

fun searchInsertPosition(){
    val nums = arrayListOf(2,3,5,6)
    val target = 4
    var found = 0
    

    //My original code but complexity is O(n)
    if (nums.contains(target)){
        found = nums.indexOf(target)
        println(found)
    }else if(target > nums[nums.size-1]){
        found = nums.size
        println(found)
    } else {
        for (i in 0..nums.size-1){
            if(target > nums[i] && target < nums[i+1]){
                found = i+1
                println(found)
            }
        }
        
        if (found == 0){
            println(0)
        }
        
    }


    //Revised code with complexity O(log n)
    var left = 0
        var right = nums.size - 1

        while (left <= right) {
            val mid = left + (right - left) / 2

            if (nums[mid] == target) {
                println(mid)
            } else if (nums[mid] < target) {
                left = mid + 1
            } else {
                right = mid - 1
            }
        }

        println(left)
}