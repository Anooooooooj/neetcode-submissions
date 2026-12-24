class Solution {
    fun solve(board: Array<CharArray>) {
        val m = board.size
        val n = board[0].size

        val visited = mutableSetOf<List<Int>>()
        fun dfs(i: Int, j : Int) {
            if(i < 0 || i >= m || j < 0 || j >= n || listOf(i,j) in visited ) {
                return 
            }

            if(board[i][j] == 'X') return 

            if(board[i][j] == 'O'){
                if(!(i == 0 || j == 0 || i == m-1 || j == n-1)) {
                    board[i][j] = 'T'
                }   
            } 

            visited.add(listOf(i,j))

            dfs(i + 1, j)
            dfs(i, j + 1)
            dfs(i - 1, j)
            dfs(i, j - 1) 
        }

        for(i in 0 until m) {
            if(board[i][0] == 'O') {
                dfs(i, 0)
            }
            if(board[i][n - 1] == 'O') {
                dfs(i , n - 1)
            }
    
        }

        for(j in 0 until n) {
            if(board[0][j] == 'O') {
                dfs(0 ,j)
            }
            if(board[m-1][j] == 'O') {
                dfs(m-1, j)
            }
        }
        for(i in 1 until m -1) {
            for(j in 1 until n -1) {
                if(i == 0 || j == 0 || i == m-1 || j == n-1) {
                    continue
                }
                if(board[i][j] == 'O') {
                    board[i][j] = 'X'
                }
                if(board[i][j] == 'T') {
                    board[i][j] = 'O'
                }
            }
        }


    }
}
