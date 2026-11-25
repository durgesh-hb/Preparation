package questions.stack.paranthesis_scring;

import java.util.Stack;

public class Longest Valid Parentheses {

    public static void main(String[] args) {
        
    }
    
    public int longestValidParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);
        int max = 0;

        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) == '('){
                stack.push(i);
            }else{
                stack.pop();
                if(stack.isEmpty()){
                    stack.push(i);
                }else{
                    max = Math.max(i-stack.peek(), max);
                }
            }
        }
        return max;
    }

}
