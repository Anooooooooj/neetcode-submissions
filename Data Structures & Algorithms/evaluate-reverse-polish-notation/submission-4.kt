import kotlin.collections.removeLastOrNull
import kotlin.collections.ArrayDeque

class Solution {
    fun evalRPN(tokens: Array<String>): Int {
        val stack = ArrayDeque<Int>()

        for(token in tokens) {
            if(token.toIntOrNull() != null ) {
                stack.addLast(token.toInt())
            } else {
                val num2 = stack.removeLastOrNull()!!
                val num1 = stack.removeLastOrNull()!! 
                

                val value = when {
                    token == "+" -> num1 + num2
                    token == "-" -> num1 - num2
                    token == "*" -> num1 * num2
                    token == "/" -> {
                        if(num1 == 0 || num2 == 0) {
                            0
                        } else {
                            num1 / num2 
                        }
                    }
                    else -> continue
                }
                stack.addLast(value)
            }
        }
        return stack.removeLastOrNull()!!

    }
}
