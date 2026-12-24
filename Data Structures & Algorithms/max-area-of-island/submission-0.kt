class Solution {
    fun maxAreaOfIsland(grid: Array<IntArray>): Int {
        var maxArea = 0

        fun dfs(i: Int, j: Int): Int {
            if(i < 0 || i >= grid.size || j < 0 || j >= grid[0].size) {
                return 0
            }

            if(grid[i][j] == 0) {
                return 0
            }

            grid[i][j] = 0

            return dfs(i + 1, j) + dfs(i - 1, j) + dfs(i, j + 1) + dfs(i, j - 1) + 1
          
        }


        for(i in grid.indices) {
            for (j in grid[0].indices) {
                if(grid[i][j] == 1) {
                    val length = dfs(i, j)
                    maxArea = maxOf(length, maxArea)
                }
            }
        }

        return maxArea


    }
}
