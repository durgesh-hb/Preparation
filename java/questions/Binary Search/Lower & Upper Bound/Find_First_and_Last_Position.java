package questions.Binary Search.Lower & Upper Bound;

public class Find_First_and_Last_Position {

    public static void main(String[] args) {
        
    }

    public int[] searchRange(int[] nums, int target) {
        
        int first = firstposition(nums, target);
        int second = secondposition(nums, target);
        return new int[]{first, second};
    }

    private int firstposition(int[] nums, int target){

        int left = 0;
        int right = nums.length-1;
        int ans = -1;
        while(left <= right){
            
            int mid = left + (right - left) / 2;
            if(nums[mid] == target){
                ans = mid;
                right = mid - 1;
                // search in the left side
            }else if(nums[mid] < target){
                left = mid + 1;
            }else{
                right = mid - 1;
            }
        }
    return ans;
    }

    private int secondposition(int[] nums, int target){
        int left = 0;
        int right = nums.length-1;
        int ans = -1;
        while(left <= right){
            
            int mid = left + (right - left) / 2;
            if(nums[mid] == target){
                ans = mid;
                left = mid + 1;
                // search in right side
            }else if(nums[mid] < target){
                left = mid + 1;
            }else{
                right = mid - 1;
            }
        }
    return ans;
    }
    
}
