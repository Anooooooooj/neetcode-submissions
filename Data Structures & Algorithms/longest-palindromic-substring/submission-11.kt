class Solution {
    fun longestPalindrome(s: String): String {
         val n = s.length
    val memo = Array(n) { arrayOfNulls<Boolean>(n) }

    var start = 0
    var maxLen = 0

    fun dfs(left: Int, right: Int): Boolean {
        if (left > right) return true

        memo[left][right]?.let { return it }

        val isPalindrome = left == right ||
            (s[left] == s[right] &&
                dfs(left + 1, right - 1))

        if (isPalindrome) {
            val len = right - left + 1

            if (len > maxLen) {
                start = left
                maxLen = len
            }
        } else {
            dfs(left + 1, right)
            dfs(left, right - 1)
        }

        memo[left][right] = isPalindrome

        return isPalindrome
    }

    dfs(0, n - 1)

    return s.substring(start, start + maxLen)


    }
}
