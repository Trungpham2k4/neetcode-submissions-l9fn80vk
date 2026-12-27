class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while(left <= right){
            int mid = (right - left)/2 + left;
            System.out.println(nums[mid] + " " + nums[left] + " " + nums[right]);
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
