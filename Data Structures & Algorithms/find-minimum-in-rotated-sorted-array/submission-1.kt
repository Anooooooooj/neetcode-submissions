class Solution {
    fun findMin(nums: IntArray): Int {
         var start = 0
        var end = nums.size -1

        if (nums.size == 1) {
            return nums[0];
        }

        if (nums[end] > nums[0]) {
            return nums[0];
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
