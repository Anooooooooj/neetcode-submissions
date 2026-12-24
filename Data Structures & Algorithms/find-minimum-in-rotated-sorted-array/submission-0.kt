class Solution {
    fun findMin(nums: IntArray): Int {
        var start = 0
        var end = nums.size - 1
        var mid = start + (end - start)/2
        
        if(nums[mid] in nums[start]..nums[end]) {
            return nums[start]
        } 
        
        
        while(start <= end) {
            val mid = (start + end) /2

            if(nums[mid] > nums[mid+1]) {
                return nums[mid + 1] 
            } else if (nums[mid-1] > nums[mid]){
                return nums[mid]
            } 

            if(nums[mid] > nums[end]) {
                start = mid + 1
            } else {
                end = mid - 1
            }
        }

        return start

    }
}
