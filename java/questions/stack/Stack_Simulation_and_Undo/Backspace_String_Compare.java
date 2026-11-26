package questions.stack.Stack_Simulation_and_Undo;

import java.util.Stack;

public class Backspace_String_Compare {

    public static void main(String[] args) {
        
    }

    public boolean backspaceCompare(String s, String t) {

        return build(s).equals(build(t));
       
    }

    public String build(String s){
        Stack<Character> stack = new Stack<>();

        for(char ch : s.toCharArray()){
            if(ch != '#'){
                stack.push(ch);
            }else{
                if(!stack.isEmpty()){
                    stack.pop();
                }
            }
        }

        StringBuilder result = new StringBuilder();
        for(char ch : stack){
            result.append(ch);
        }

        return result.toString();
    }
    
}
