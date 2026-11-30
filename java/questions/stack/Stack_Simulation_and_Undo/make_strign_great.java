package questions.stack.Stack_Simulation_and_Undo;

public class make_strign_great {
    
    public static void main(String[] args) {
        
    }

    public String makeGood(String s) {
        
        StringBuilder sb = new StringBuilder();

        for(char ch : s.toCharArray()){
            int len = sb.length();

            if(len > 0 && Character.toLowerCase(sb.charAt(len-1)) == Character.toLowerCase(ch) && sb.charAt(len-1) != ch){
                sb.deleteCharAt(len-1);
            }else{
                sb.append(ch);
            }
        }
        return sb.toString();
    }

}
