class Solution {
    fun twoSum(nums: IntArray, target: Int): IntArray {
        val positionMap = mutableMapOf<Int, List<Int>>()
        
        nums.forEachIndexed { index, value -> 
            positionMap[value] = (positionMap[value] ?: emptyList()) + listOf(index) 
        }

        val result = intArrayOf(-1,-1)
        nums.forEachIndexed { index, value ->

            if(target - value == value) {
                val remainder = positionMap[value]?.filter{it != index}
                if(remainder.isNullOrEmpty()) return@forEachIndexed
                else {
                    result[0] = index
                    result[1] = remainder.firstOrNull() ?: -1
                }
                
            } else {
                val remainder = positionMap[target - value]?.firstOrNull()
                if(remainder == null) return@forEachIndexed
                else {
                    result[0] = index
                    result[1] = remainder
                }
            }
            
        }

        return result.sorted().toIntArray()
    }
}
