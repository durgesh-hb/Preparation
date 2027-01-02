public class Find_kth_rotation {
    
    public static void main(String[] args) {
        
    }

    public int findKRotation(int arr[]) {
    
        for(int i=0; i<arr.length-1; i++){
            if(arr[i] > arr[i+1]){
                return i+1;
            }
        }
        return 0;
    }

}
