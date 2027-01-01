package questions.others.leetcodeChallenge;

public class L278 {

    public static void main(String[] args) {
        
    }

    /* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

      //here isBadVersion is methode which returns the versin is good or bad 
public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        
        int left = 1;
        int right = n;

        while(left < right){
            int mid = left + (right - left) / 2;
            
            boolean result = isBadVersion(mid);

            if(result == true){
                right = mid;
            }else{
                left = mid + 1;
            }
        }
        return left;
    }
}
    
}
