package questions.stack.recursive

import java.util.Stack;

stack;

public class insert_bottom_of_stack {

    public static void main(String[] args) {
        
    }

    public Stack<Integer> insertAtBottom(Stack<Integer> st, int x) {
        // code here
        if(st.isEmpty()){
            return st;
        }
        
        int temp = st.pop();
        insertAtBottom(st,x);
        
        if(st.isEmpty()){
            st.push(x);
        }
        
        st.push(temp);
        
        return st;
        
    }
    
}
