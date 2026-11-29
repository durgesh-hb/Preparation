package questions.others.infi;

public class Range_Sum_Query_Immutable {

    int[] prefix;

    public Range_Sum_Query_Immutable(int[] nums) {
        
        prefix = new int[nums.length];
        prefix[0] = nums[0];

        for(int i=1; i<nums.length; i++){
            prefix[i] = prefix[i-1] + nums[i];
        }

    }
    
    public int sumRange(int left, int right) {

        if(left == 0){
            return prefix[right];
        }
        
        return prefix[right] - prefix[left-1];

    }

    public static void main(String[] args) {

        int[] arr = {-2, 0, 3, -5, 2, -1};
        
        Range_Sum_Query_Immutable ob = new Range_Sum_Query_Immutable(arr);

        int result = ob.sumRange(2, 5);

        System.out.println(result);

    }
    
}
