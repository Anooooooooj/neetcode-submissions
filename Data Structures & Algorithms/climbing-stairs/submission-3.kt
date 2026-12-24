class Solution {
    fun climbStairs(n: Int): Int {
        val array = IntArray(n + 1) { -1 }

        if(n == 1 )return 1

        fun sst(rem: Int): Int {

            if(rem < 0) {
                return 0
            }
            
            if(array[rem] != -1) return array[rem]

            if(rem == 0) {
                return 1
            }
            // 1
            val total = sst(rem -1) + sst(rem - 2)
            array[rem] = total
            return total

        }
        
        return sst(n)
    }
}
