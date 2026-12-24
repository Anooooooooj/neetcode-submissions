class Solution {
    fun solveNQueens(n: Int): List<List<String>> {
        val res = mutableSetOf<List<String>>()

        val cols = mutableSetOf<Int>() 
        val posDiagnol = mutableSetOf<Int>() // r + c
        val negDiagnol = mutableSetOf<Int>() // r - c

        val board = MutableList(n) {
            MutableList(n) { "." }
        }

        fun dfs(i: Int) {
            
            if(i == n) {
                val resBoard = board.map { it.joinToString("")}  
                res.add(resBoard)
                return
            }

            for(j in 0 until n) {
                if(j !in cols && (i + j) !in  posDiagnol && (i-j) !in negDiagnol) {
                    cols.add(j)
                    posDiagnol.add(i+j)
                    negDiagnol.add(i-j)
                    board[i][j] = "Q"

                    dfs(i + 1)

                    cols.remove(j)
                    posDiagnol.remove(i+j)
                    negDiagnol.remove(i-j)
                    board[i][j] = "."
                }

                
            }

        }

        dfs(0)

        return res.toList()

    }
}
