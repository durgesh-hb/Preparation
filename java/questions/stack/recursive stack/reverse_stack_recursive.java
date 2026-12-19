package questions.stack.recursive

import java.util.Stack;

public class reverse_stack_recuresive {

    public static void main(String[] args) {
        
    }

    public void reverseStack(Stack<Integer> st) {
        // code here
        if(st.isEmpty()){
            return;
        }
        
        int top = st.pop();// 4,3,2,1 <- top
        reverseStack(st);
        insertAtBottom(st, top);
        
    }
    
    private void insertAtBottom(Stack<Integer> s, int x){
        
        if(s.isEmpty()){// empty push
            s.push(x);
            return;
        }
        
        int temp = s.pop(); //not empty temporary pop it 
        insertAtBottom(s,x); // until empty
        s.push(temp); // then push it ack
        
    }
    
}
