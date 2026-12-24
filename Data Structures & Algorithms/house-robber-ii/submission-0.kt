class Solution {
    fun rob(nums: IntArray): Int {
        val memo1 = IntArray(nums.size) {-1}
        val memo2 = IntArray(nums.size) {-1}

        val n = nums.size
        fun sst(i: Int, used: Boolean, previous: Int): Int {
            if(i >= n) {
                return 0
            }

            if(i == n-1) {
                if(used) {
                    return 0
                }
            }

            if(used) {
                if(memo1[i] != -1) return memo1[i]
            } else {
                 if(memo2[i] != -1) return memo2[i]
            }

            var skip = 0
            var rob = 0

            skip = sst(i + 1, if(i == 0) false else used, i)

            if(i - previous >= 1) {
                rob = nums[i] + sst(i + 2, if(i == 0) true else used, i)
            }

            val max = maxOf(rob, skip)


            if(used) {
                memo1[i] = max
                return memo1[i]
            } else {
                memo2[i] = max
                return memo2[i]
            }
        }

        return sst(0, false, -1)
        
    }
}
