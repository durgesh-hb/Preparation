package questions.stack.Stack_Simulation_and_Undo;

public class Remove_All_Adjacent_Duplicates {

    public static void main(String[] args) {
        
    }

    public String removeDuplicates(String s) {

        StringBuilder sb = new StringBuilder();

        for(char ch : s.toCharArray()){

            int len = sb.length();
            // before adding check weather the previous is same as current
            if(len > 0 && sb.charAt(len-1) == ch){
                sb.deleteCharAt(len-1);
            }else{
                sb.append(ch);
            }

        }
        return sb.toString();
    }
    
}
