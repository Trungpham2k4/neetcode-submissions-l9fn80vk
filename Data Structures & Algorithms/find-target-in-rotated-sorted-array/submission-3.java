class Solution {
    // Intuition: When using binary search, we can recognize this pattern
    // When diving an array into 2 halves, one of them must be sorted 
    // or both must be sorted (best-case scenario)
    // For case 1 half sorted, we will check for 2 cases:
    // If the left half is sorted and target is in that half so it must >= nums[left] and < nums[mid]
    // Else it will be in the unsorted half where the condition will always be nums[mid] > nums[right]
    // If the right half is sorted so it will be the same as above and the other half will have condition nums[left] > nums[mid]
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while(left <= right){
            int mid = (right - left)/2 + left;
            if(nums[mid] == target) return mid;
            if(target >= nums[left] && target < nums[mid]){
                right = mid - 1;
                continue;
            }else if (nums[mid] > nums[right]){
                left = mid + 1;
                continue;
            }
            if (target <= nums[right] && target > nums[mid]){
                left = mid + 1;
            }else{
                right = mid - 1;
            }
        }
        return -1;
    }
}
