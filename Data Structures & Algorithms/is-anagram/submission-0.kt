class Solution {
    fun isAnagram(s: String, t: String): Boolean {
        val map1 = mutableMapOf<Char, Int>()
        val map2 = mutableMapOf<Char, Int>()

        s.forEach {
            map1[it] = (map1[it] ?: 0)  + 1
        }

        t.forEach {
            map2[it] = (map2[it] ?: 0)  + 1
        }

        if(map1.keys.size != map2.keys.size) {
            return false
        }

        var result = true
        map1.keys.forEach {
            if(map2[it] != map1[it]) {
                result = false
                return@forEach
            }
        }

        return result
    }
}
