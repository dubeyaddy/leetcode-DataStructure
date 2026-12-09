/*You are climbing a staircase. It takes n steps to reach the top.

Each time you can either climb 1 or 2 steps. In how many distinct ways can you climb to the top? */

fun climbStairs(n: Int): Int {
    val n = 5
    
    if (n <= 2) System.out.println(n)

    val dp = IntArray(n + 1)

    dp[1] = 1
    dp[2] = 2

    for (i in 3..n) {
        dp[i] = dp[i - 1] + dp[i - 2]
    }

    System.out.println(dp[n])
}