package questions.others.leetcodeChallenge;

public class L1961 {
    
    public static void main(String[] args) {
        
    }

    public boolean isPrefixString(String s, String[] words) {
        
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<words.length; i++){

            if(sb.length() > s.length()){
                return false;
            }

            sb.append(words[i]);

            if(sb.toString().equals(s)){
                return true;
            }

        }
        return false;
    }
}
