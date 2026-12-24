class Solution {
    fun lengthOfLongestSubstring(s: String): Int {
        var start = 0
        var end = 1

        if(s.length == 1) return 1

        if(s.length == 0) return 0

        var max = -1

        val map = mutableMapOf<Char, Int>()
        map[s[start]] = start
        
        while(end < s.length) {
            
            if(map[s[end]] == null || (map[s[end]] ?: 0) < start) {
                map[s[end]] = end
            } else {
                max = maxOf(max, end - start)
                start = (map[s[end]] ?: 0) + 1
                map[s[end]] = end
            }

            end += 1   
        }

        max = maxOf(max, end - start)

        return max
    }
}
