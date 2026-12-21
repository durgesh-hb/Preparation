package questions.Binary Search.classic binary search;

public class sqrt {
    
    public static void main(String[] args) {
        
    }

    public int mySqrt(int x) {
        
        if(x < 2){
            return x;
        }

        long left = 1;
        long right = x/2;

        while(left <= right){

            long mid = left + (right - left) / 2;
            long square = mid * mid;

            if(square == x) return (int)mid;
            
            if(square < x) left = mid + 1;
            else right = mid  - 1;

        }
        return (int)right;
    }
    
}
