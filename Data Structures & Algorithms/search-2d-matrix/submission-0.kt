class Solution {
    fun searchMatrix(matrix: Array<IntArray>, target: Int): Boolean {
        var start = 0
        var end = matrix.size - 1
        var index = 0
        while(start <= end) {
            val mid = (start + end)/2
            if(target > matrix[mid][0] ) {
                index = start
                start = mid + 1
            } else if(target < matrix[mid][0]) {
                end = mid - 1
                index = end
            } else {
                return true
            }
            
        }

        if(index < 0 || index > matrix.size - 1) return false
        val finalIndex = matrix[index].binarySearch(target)
        return finalIndex >= 0 

    }

    

}
