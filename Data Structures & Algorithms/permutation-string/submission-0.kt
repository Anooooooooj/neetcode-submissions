class Solution {
    fun checkInclusion(s1: String, s2: String): Boolean {
        val map = mutableMapOf<Char, Int>()

        for (char in s1) {
            map[char] = (map[char] ?: 0) + 1
        }   
        if(s2.length == 1) return s2.contains(s1)

        var start = 0
        var end = 0

        if(s1.length > s2.length) return false
        
        while(end < s2.length) {
            end = start + s1.length
            val tempMap = map.toMutableMap() 
            for(i in start..<end) {
                if(tempMap[s2[i]] != null  && (tempMap[s2[i]]?:0) > 0) {
                    tempMap[s2[i]] = (tempMap[s2[i]] ?: 0) -1
                    if( tempMap[s2[i]] == 0) {
                        tempMap.remove(s2[i])
                    }
                } else {
                    break
                }
            }

            if(tempMap.isEmpty()) {
                return true 
            } else {
                start += 1
            }
        }
 

        return false

    }
    
}
