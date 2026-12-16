package questions.others.leetcodeChallenge;

public class L3738 {

    public static void main(String[] args) {
        
    }

    public int longestSubarray(int[] nums) {

        int[] left = new int[nums.length];
        int ans = 1;
        left[0] = 1;
        // calculate left
        for(int i=1; i<nums.length; i++){
             left[i] = (nums[i] >= nums[i-1]) ? left[i-1] + 1 : 1;
             ans = Math.max(ans, left[i]);
        }
        
         // calculate right
        int[] right = new int[nums.length];
        right[nums.length-1] = 1;
 
        for(int i=nums.length-2; i>=0; i--){
             right[i] = (nums[i] <= nums[i+1]) ? right[i+1] + 1 : 1;
             ans = Math.max(ans, right[i]);
        }
 
        for(int i=0; i<nums.length; i++){
             // take left
             if(i > 0){                                       
                 ans = Math.max(ans, left[i-1] + 1);
             }
 
             // take right
             if(i < nums.length-1){                          
                 ans = Math.max(ans, right[i+1] + 1);
 
             // try to join both else return max of left or right
             // If this condition fails, we cannot join both sides, but we can still take the best result from either side.
             if(i > 0 && i < nums.length-1 && nums[i-1] <= nums[i+1]){
                 ans = Math.max(ans, left[i-1] + 1 + right[i+1]);
             }
 
        }
    
     }
      return ans;
    
}
}
