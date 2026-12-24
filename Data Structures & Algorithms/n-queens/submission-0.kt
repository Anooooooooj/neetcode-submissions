class Solution {
    fun solveNQueens(n: Int): List<List<String>> {
            val res = mutableSetOf<List<String>>()
        data class State(
            val i: Int,
            val path: List<List<Int>>,
            val board: List<List<String>>
        )
        val dirs = listOf(listOf(1,0), listOf(-1, 0), listOf(0, 1), listOf(0, -1))

        fun isDiagnol(i: Int, j: Int, list: List<List<Int>>): Boolean {
            list.forEach {
                if(abs(i - it[0]) == abs(j - it[1])) {
                    return true
                }
            }
            return false 

        }

        fun isHorizontal(i: Int, j: Int, list: List<List<Int>>): Boolean {
            list.forEach {
                if(j == it[1]) {
                    return true
                }
            }
            return false 

        }

        fun isVertical(i: Int, j: Int, list: List<List<Int>>): Boolean {
            list.forEach {
                if(i == it[0]) {
                    return true
                }
            }
            return false 

        }

        val queue = ArrayDeque<State>()    


        val board = List(n) {
            List(n) { "." }
        }

        queue.addLast(State(0, emptyList(), board))

        while(!queue.isEmpty()) {
            
            val state = queue.removeFirst()!!

            if(state.path.size == n) {
                res.add(state.board.map { it.joinToString("")} )
            }

            for(j in 0 until n) {
                if(!isDiagnol(state.i, j, state.path) && !isVertical(state.i, j, state.path) && !isHorizontal(state.i, j, state.path)) {
                    val newBoard = state.board.map { it.toMutableList() }.toMutableList()
                    newBoard[state.i][j] = "Q"
                    queue.addLast(State(state.i + 1, state.path + listOf(listOf(state.i, j)), newBoard))
                }
            }

        }

    
        return res.toList()

            
    }
}
