public class Count_Occurrences {
    
    public static void main(String[] args) {
        
    }

    int countFreq(int[] arr, int target) {
        int first = firstOccurrences(arr, target);
        int second = secondOccurrences(arr, target);
        
        if(first == -1){
            return 0;
        }
        return second - first + 1;
     }
     
     private int firstOccurrences(int[] arr, int target){
         
         int left = 0;
         int right = arr.length-1;
         int ans = -1;
         
         while(left <= right){
             
             int mid = left + (right - left) / 2;
             
             if(arr[mid] == target){
                 ans = mid;
                 right = mid -1;
             }else if(arr[mid] > target){
                 right = mid - 1;
             }else{
                 left = mid + 1;
             }
         }
         return ans;
     }
     
     private int secondOccurrences(int[] arr, int target){
         
         int left = 0;
         int right = arr.length-1;
         int ans = -1;
         
         while(left <= right){
             
             int mid = left + (right - left) / 2;
             
             if(arr[mid] == target){
                 ans = mid;
                 left = mid + 1;
             }else if(arr[mid] > target){
                 right = mid - 1;
             }else{
                 left = mid + 1;
             }
         }
         return ans;
     }
}
