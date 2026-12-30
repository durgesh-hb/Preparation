package questions.others.leetcodeChallenge;

import java.util.HashMap;

public class L2053 {

    public String kthDistinct(String[] arr, int k) {

        HashMap<String, Integer> map = new HashMap<>();

        for(String word : arr){
            if(map.containsKey(word)){
                map.put(word, map.getOrDefault(word,0)+1);
            }else{
                map.put(word, 1);
        
            }       
        }

        int count = 0;
        for(String word : arr){

            int value = map.get(word);
            if(value == 1){
                count++;
            }

            if(count == k){
                return word;
            }

        }
        return "";
    }
    
}
