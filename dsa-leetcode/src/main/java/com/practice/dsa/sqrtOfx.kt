

fun sqrtx(){

    //My Original logic but it is not feasible for large number 2147395599 as calculation reahces to 1 billion
    // val x = 2147395599
    // var i = 1
    // if(x == 0){
    //     println(0)
    // }else{
    //    println(1) 
    // }
    // while (i <= x/2 && x > 2){
    //     if (i.toLong()*i <= x){
    //         println(i)
    //     }
    //     i++
    // }

    //Actual solution 
    if (x < 2) {
        return x
    }

    var low = 1
    var high = x / 2
    var result = 0

    while (low <= high) {

        val mid = low + (high - low) / 2
        val square = mid.toLong() * mid

        if (square == x.toLong()) {
            println (mid)
        } else if (square < x) {
            result = mid
            low = mid + 1
        } else {
            high = mid - 1
        }
    }

    println(result)
}