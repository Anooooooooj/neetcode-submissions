class Solution {
    fun rob(nums: IntArray): Int {
        val memo = IntArray(nums.size) { -1 }

        // skip = 0
        // rob = 1
        // none = -1

        fun sst(i: Int, previous: Int) : Int {
            if(i >= nums.size) {
                return 0
            }

            if(memo[i] != -1) return memo[i]


            var skip = 0
            var rob = 0
            if(previous == 1) {
                skip = sst(i + 1, 0)
            } else {
                skip = sst(i + 1, 0)
                rob = nums[i] + sst(i + 2, 1)
            }

            memo[i] = maxOf(skip, rob)

            return memo[i]
            
        }

        return sst(0, -1)
    }
}
