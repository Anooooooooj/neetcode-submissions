class Solution {
    fun groupAnagrams(strs: Array<String>): List<List<String>> {
        val map = mutableMapOf<String, List<Int>>()

        strs.forEachIndexed { index, value -> 
            val sorted = value.toCharArray().sorted().joinToString("")
            map[sorted] = (map[sorted] ?: emptyList()) + listOf(index)
        }

        return map.values.map {
            it.map {
                strs[it]
            }
        }
    }
}
