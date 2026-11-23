package questions.stack.paranthesis_scring;

import java.util.Stack;

class scroe_parantheses{

    public static void main(String[] args) {
        
    }

    // use this for interviews it's simple 
    public int scoreOfParentheses(String s) {

        Stack<Integer> stack = new Stack();
        stack.push(0);// to check previous score

        for(char ch : s.toCharArray()){
            if(ch == '('){ // keep pushing if it's opening
                stack.push(0);
            }else{
                int val = stack.pop();
                int score = Math.max(2*val , 1);
                stack.push(score + stack.pop());
            }
        }
        return stack.pop();
    }

    // optimized space using the shit operator
    public int scoreOfParenthesesshift(String s) {

        int count = 0;
        int score = 0;

        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) == '('){
                count++;
            }else{
                count--;
                if(s.charAt(i-1) == '('){
                    score += 1 << count;
                }
            }
        }
        return score;
    }
}