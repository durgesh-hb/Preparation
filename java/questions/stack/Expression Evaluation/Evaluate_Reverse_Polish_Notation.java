package questions.stack.Expression

import java.util.Stack;

Evaluation;

public class Evaluate_Reverse_Polish_Notation {

    public static void main(String[] args) {
        
    }

    public int evalRPN(String[] tokens) {
        
        Stack<Integer> stack = new Stack<>();

        for (String ch : tokens) {
            if (ch.equals("+") || ch.equals("-") || ch.equals("*") || ch.equals("/")) {
                int a = stack.pop(); // Second operand
                int b = stack.pop(); // First operand
                int val = 0;

                if (ch.equals("+")) val = b + a;
                if (ch.equals("-")) val = b - a;
                if (ch.equals("*")) val = b * a;
                if (ch.equals("/")) val = b / a;
                
                stack.push(val);
            } else {
                stack.push(Integer.parseInt(ch));
            }
        }
        return stack.peek();
    }
    
}
