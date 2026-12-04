package questions.stack.stack

import java.util.Stack;

public class Implement_Queue_using_Stack {

    
    Stack<Integer> stack1;
    Stack<Integer> stack2;

    public MyQueue() {
        stack1 = new Stack<>();
        stack2 = new Stack<>();
    }
    
    public void push(int x) {

        while(!stack1.isEmpty()){
            stack2.push(stack1.pop());
        }

        stack1.push(x);

        while(!stack2.isEmpty()){
            stack1.push(stack2.pop());
        }
        
    }
    
    public int pop() {

        return stack1.pop();
        
    }
    
    public int peek() {

        return stack1.peek();
        
    }
    
    public boolean empty() {
        return stack1.isEmpty();
    }

    // ------- optimized --------

    Stack<Integer> stack1;
    Stack<Integer> stack2;

    public MyQueue() {
        stack1 = new Stack<>();
        stack2 = new Stack<>();
    }
    
    public void push(int x) {

       stack1.push(x);

    }
    
    public int pop() {

        if(stack2.isEmpty()){
            while(!stack1.isEmpty()){
                stack2.push(stack1.pop());
            }
        }
        return stack2.pop();
    }
    
    public int peek() {

        if(stack2.isEmpty()){
            while(!stack1.isEmpty()){
                stack2.push(stack1.pop());
            }
        }
        return stack2.peek();
        
    }
    
    public boolean empty() {
        return stack1.isEmpty() && stack2.isEmpty();
    }
    
}
