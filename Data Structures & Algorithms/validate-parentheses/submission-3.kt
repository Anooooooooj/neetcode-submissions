class Solution {
    fun isValid(s: String): Boolean {
        val stack = ArrayDeque<Char>()
        
        for(char in s.toCharArray()) {
            if(!isOpen(char) && !isClose(char)) {
                continue
            }

            if(isOpen(char)) {
                stack.addLast(char)
            } else {
                if (stack.isEmpty()) return false
                val top = stack.removeLast()
                if (!isMatching(top, char)) return false
            }
        }

        return stack.isEmpty()
    }
    
    fun isOpen(c: Char): Boolean {
        return c == '(' || c == '{' || c == '['
    }

    fun isClose(c: Char): Boolean {
        return c == ')' || c == '}' || c == ']'
    }

    fun isMatching(open: Char, close: Char): Boolean {
        return (open == '(' && close == ')') ||
               (open == '{' && close == '}') ||
               (open == '[' && close == ']')
    }
}