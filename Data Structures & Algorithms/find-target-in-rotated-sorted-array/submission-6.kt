class Solution {
    fun search(nums: IntArray, target: Int): Int {
        var start = 0
        var end = nums.size - 1
        var mid = (start + end)/2

        var min = 0
        var found = false

        if (nums.size == 1) {
            return if(target == nums[0]) 0 else -1
        }

        if (nums[end] > nums[0]) {
            min = 0
            found = true
        }

        if(!found) {
            while(start <= end) {
                mid = (start + end)/2

                if(nums[mid] > nums[mid +1]) {
                    min = mid + 1
                    found = true
                    break
                } else if(nums[mid -1] > nums[mid]) {
                    min = mid
                    found = true
                    break
                }
                
                if(nums[mid] > nums[end]) {
                    start = mid + 1
                } else {
                    end = mid - 1 
                }
            }
        }

        if(!found) {
            min = start
        }
        
        
        println(min)

        // binary search left half    
        val start1 = 0
        val end1 = min - 1
        var result = nums.slice(start1..end1).binarySearch(target)
        if(result >= 0) return result

        val start2 = min
        val end2 = nums.size - 1
        result = nums.slice(start2..end2).binarySearch(target)

        return if(result >= 0) end1 + result + 1 else -1

    }
}
