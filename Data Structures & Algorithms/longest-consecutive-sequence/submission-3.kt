class Solution {
    fun longestConsecutive(nums: IntArray): Int {
        if (nums.isEmpty()) return 0
        val set = nums.toSet()
        val seen = mutableSetOf<Int>()
        var maxLen = 0
        var i = 0
        
        while(i < nums.size) {
            val num = nums[i]

            if(seen.contains(num)) {
                i += 1
                continue
            } 

    
            var j = 1
            while(set.contains(num + j)) {
                seen.add(num+j)
                j += 1
            }

            i += 1
            maxLen = maxOf(j, maxLen)
        }

        return maxLen

    }
}
