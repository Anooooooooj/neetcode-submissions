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

        traverse(emptyList(), nums.toList())
        

        return res
    }
}
