package questions.stack.stack

import java.util.Stack;

public class min_stack {

    Stack<Integer> main;
    Stack<Integer> min;

    public min_stack() {

        main = new Stack<>();
        min = new Stack<>();
        
    }
    
    public void push(int value) {

        main.push(value);

        if(min.isEmpty()){
            min.push(value);
        }else{
            if(min.peek() >= value){
                min.push(value);
            }else{
                min.push(min.peek());
            }
        }

        
    }
    
    public void pop() {

        if(!main.isEmpty()){
            main.pop();
        }

        if(!min.isEmpty()){
            min.pop();
        }
        
    }
    
    public int top() {

        return main.peek();
        
    }
    
    public int getMin() {

        return min.peek();
        
    }
    
}
