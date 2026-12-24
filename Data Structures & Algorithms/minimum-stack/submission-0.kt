import kotlin.collections.ArrayDeque
class MinStack() {

    val stack = ArrayDeque<Int>()
    val minStack = ArrayDeque<Int>()

    fun push(`val`: Int) {
       stack.addLast(`val`)
       minStack.addLast(minOf(`val`, minStack.lastOrNull() ?: Int.MAX_VALUE))
    }

    fun pop() {
        stack.removeLastOrNull()!!
        minStack.removeLastOrNull()!!
    }

    fun top(): Int {
        return stack.lastOrNull()!!
    }

    fun getMin(): Int {
        return minStack.lastOrNull()!!
    }
}
