package questions.stack.Expression Evaluation;

import java.util.Stack;


public class basic_calculator_II {

    public static void main(String[] args) {
        
    }

    public int calculate(String s) {
        
        Stack<Integer> stack = new Stack<>();
 
        int num = 0;
        char op = '+';
 
        for(int i=0; i<=s.length(); i++){
             // tricking to handle last char by +
             char ch = (i == s.length()) ? '+' : s.charAt(i);
 
             if(Character.isDigit(ch)){
                 num = num * 10 + (ch -'0'); 
             }
 
             if(ch != ' ' && !Character.isDigit(ch)){
                 if(op == '+'){
                     stack.push(num);
                 }else if(op == '-'){
                     stack.push(-num);
                 }else if(op == '*'){
                     stack.push(stack.pop()*num);
                 }else if(op == '/'){
                     stack.push(stack.pop()/num);
                 }
 
             num = 0;
             op = ch;
             }
             
        }
 
        int ans = 0;
        while(!stack.isEmpty()){
             ans += stack.pop();
        }
         return ans;
     }
    
}
