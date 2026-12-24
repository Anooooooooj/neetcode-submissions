class Solution {
    fun permute(nums: IntArray): List<List<Int>> {
        val res = mutableListOf<List<Int>>()
        

        fun traverse(result: List<Int>, rem: List<Int>) {

            if(rem.isEmpty()) {
                res.add(result)
                return
            }

            for(value in rem) {
                traverse(result + listOf(value), rem - listOf(value))
            }

        }


        for(num in nums) {
            traverse(listOf(num), nums.toList() - listOf(num))
        }

        return res
    }
}
