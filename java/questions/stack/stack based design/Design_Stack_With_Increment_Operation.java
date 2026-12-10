import java.util.Stack;

class CustomStack {

    Stack<Integer> stack;
    int[] arr;
    int top = -1;

    public CustomStack(int maxSize) {
        stack = new Stack<>();
        arr = new int[maxSize];
    }
     
    public void push(int x) {

        if(top < arr.length-1){
            stack.push(x);
            top++;
        }
    }
    
    public int pop() {

        if(top == -1){
            return -1;
        }

        int result = stack.pop() + arr[top];

        if(top > 0){
            arr[top-1] += arr[top];
        }

        arr[top] = 0;
        top--;
        
        return result;
    }
    
    public void increment(int k, int val) {
        if(top >= 0){
            // Because sometimes k is bigger than the number of elements in our stack
            int idx = Math.min(top, k-1);
            arr[idx] += val;
        }
    }