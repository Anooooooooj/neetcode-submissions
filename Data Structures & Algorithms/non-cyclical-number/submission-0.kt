class Solution {
    fun isHappy(n: Int): Boolean {
        val visited = mutableSetOf<Int>()
        var num = n
        while(true) {
            visited.add(num)
            var sum = 0
            while(num > 0) {
                val digit = num%10
                sum += (digit*digit)
                num = num/10
            }

            if(sum == 1) {
                return true
            }

            if(sum in visited) {
                return false
            }

            num = sum

        }
    }
}
