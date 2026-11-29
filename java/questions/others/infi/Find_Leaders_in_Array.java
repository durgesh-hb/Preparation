package questions.others.infi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Find_Leaders_in_Array {

    public static void main(String[] args) {
        
    }
    
    static void findgreat(int[] arr){
		
		List<Integer> list = new ArrayList<>();
		
		int right_max = 0;
		list.add(arr[arr.length-1]);
		
		for(int i=arr.length-2; i>=0; i--) {
			if(arr[i] > right_max) {
				right_max = arr[i];
				list.add(arr[i]);
			}
		}
		Collections.reverse(list);
		
		System.out.println(list);
	}

}
