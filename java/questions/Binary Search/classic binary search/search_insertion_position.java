package questions.Binary Search.classic binary search;

public class search_insertion_position {

    public static void main(String[] args) {
        
    }

    public int searchInsert(int[] nums, int target) {
        
        int left = 0;
        int right = nums.length-1;

        while(left <= right){

            int mid = left + (right - left) / 2;

            if(nums[mid] == target){
                return mid;
            }

            if(nums[mid] < target){
                left = mid + 1;
            }else{
                right = mid - 1;
            }

        }
    return left;
    }
    
}
