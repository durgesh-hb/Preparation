package questions.stack.stack

import java.util.LinkedList;
import java.util.Queue;

based design;

public class Implement_Stack_using_Queues {
    
    public static void main(String[] args) {
        
    }

    Queue<Integer> q1;
    Queue<Integer> q2;

    public MyStack() {

        q1 = new LinkedList<>();
        q2 = new LinkedList<>();
        
    }
    
    public void push(int x) {

        q2.offer(x);
        while(!q1.isEmpty()){
            q2.offer(q1.poll());
        }

        q1 = q2;
        q2 = new LinkedList<>();
        
    }
    
    public int pop() {
        return q1.poll();
    }
    
    public int top() {
        return q1.peek();
    }
    
    public boolean empty() {
        return q1.isEmpty();
    }

}
