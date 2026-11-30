package questions.stack.Stack_Simulation_and_Undo;

public class Minimum_String_Length_After_Removing_Substrings {

    public static void main(String[] args) {
        
    }

    public int minLength(String s) {
        
        StringBuilder sb = new StringBuilder();

        for(char ch : s.toCharArray()){
            int len = sb.length();

            if(len > 0 && sb.charAt(len-1) == 'A' && ch == 'B'){
                sb.deleteCharAt(len-1);
            }else if(len > 0 && sb.charAt(len-1) == 'C' && ch == 'D'){
                sb.deleteCharAt(len-1);
            }else{
                sb.append(ch);
            }
        }

        return sb.length();
    }

}
