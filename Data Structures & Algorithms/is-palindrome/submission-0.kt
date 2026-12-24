class Solution {
    fun isPalindrome(s: String): Boolean {
        var left = 0
        var right = s.length - 1

        while (left <= right) {
            val lChar = s[left]
            val rChar = s[right]
            if(!lChar.isLetterOrDigit()) {
                left += 1
                continue
            }

            if(!rChar.isLetterOrDigit()) {
                right -= 1
                continue
            }

            if(lChar.equals(rChar, true)) {
                left += 1
                right -= 1
                continue
            } else {
                return false
            }
        }

        return true 
    }
}
