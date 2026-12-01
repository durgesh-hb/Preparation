package questions.stack.Expression Evaluation;

public class Decode_String {

    public static void main(String[] args) {
        
    }

    public String decodeString(String s) {

        Stack<Character> stack = new Stack<>();

        for(char ch : s.toCharArray()){

            if(ch != ']'){
                stack.push(ch);
            }else{

                StringBuilder str = new StringBuilder();
                while(stack.peek() != '['){
                    str.insert(0, stack.pop());
                }

                stack.pop();

                StringBuilder number = new StringBuilder();
                while(!stack.isEmpty() && Character.isDigit(stack.peek())){
                    number.insert(0, stack.pop());
                }

                int repeat = Integer.parseInt(number.toString());

                StringBuilder repeated = new StringBuilder();

                for(int i=0; i<repeat; i++){
                    repeated.append(str);
                }

                for(char chh : repeated.toString().toCharArray()){
                    stack.push(chh);
                }

            }

        }

        StringBuilder ans = new StringBuilder();
        while(!stack.isEmpty()){
            ans.insert(0, stack.pop());
        }

        return ans.toString();
    }
    
}
