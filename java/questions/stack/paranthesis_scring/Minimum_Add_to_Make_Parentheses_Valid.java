package questions.stack.paranthesis_scring;

import java.util.Stack;

public class Minimum_Add_to_Make_Parentheses_Valid {

    public static void main(String[] args) {
        
    }

    public int minAddToMakeValid(String s) {

    Stack<Character> stack = new Stack<>();
    int closing = 0;

       for(char ch : s.toCharArray()){
            if(ch == '('){
                stack.push(ch);
            }else{
                if(!stack.isEmpty()){
                    stack.pop();
                }else{
                    closing++;
                }
            }
       }
       return stack.size() + closing;
    }
 }