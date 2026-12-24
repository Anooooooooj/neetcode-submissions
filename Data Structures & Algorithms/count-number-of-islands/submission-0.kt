class Solution {
    fun numIslands(grid: Array<CharArray>): Int {

        var count = 0

        fun dfs(i: Int, j: Int) {
            if(i < 0 || i >= grid.size || j < 0 || j >= grid[0].size) {
                return 
            }

            if(grid[i][j] == '0') {
                return 
            }

            grid[i][j] = '0'

            dfs(i + 1, j)
            dfs(i, j + 1)
            dfs(i - 1, j)
            dfs(i, j - 1)
            

        }

        for(i in grid.indices) {
            for (j in grid[0].indices) {
                if(grid[i][j] == '1') {
                    count += 1
                    dfs(i, j)
                }
            }
        }

        return count
    }


}
