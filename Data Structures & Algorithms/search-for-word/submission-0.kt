class Solution {
    fun exist(board: Array<CharArray>, word: String): Boolean {
        
        val len = board.size
        val bre = board[0].size
        var result = false

        val path = mutableSetOf<List<Int>>()

        fun traverse(i: Int, j: Int, index: Int) {
            if(index == word.length) {
                result = true
                return
            }

            if(i < 0 || j < 0 || i >= len || j >= bre || board[i][j] != word[index] || path.contains(listOf(i,j))) {
                return
            }

            path.add(listOf(i, j))

            traverse(i + 1, j, index + 1)
            traverse(i, j + 1, index + 1)
            traverse(i - 1, j, index + 1)
            traverse(i, j - 1, index + 1)

            path.remove(listOf(i, j))

        }

        for(i in board.indices) {
            for (j in board[i].indices) {
                if(board[i][j] == word[0]) {
                    traverse(i, j, 0)
                }
            }
        }

        return result

        
    }
}
