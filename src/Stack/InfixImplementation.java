package Stack;

import java.util.Scanner;
import java.util.Stack;

public class InfixImplementation {

    public static int precedence(char ch){
        if(ch=='+' || ch == '-') return 1;
        if(ch=='*' || ch == '/') return 2;
        return 0;
    }

    public static void process(Stack<Integer> val, Stack<Character> op){
        int v2 = val.pop(); 
        int v1 = val.pop();
        char opr = op.pop();

        int res = 0;
        if(opr == '+') res = v1 + v2;
        else if(opr == '-') res = v1 - v2;
        else if(opr == '*') res = v1 * v2;
        else if(opr == '/') res = v1 / v2;

        val.push(res);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        Stack<Integer> val = new Stack<>();
        Stack<Character> op = new Stack<>();

        for(int i = 0; i<str.length(); i++){
            char ch = str.charAt(i);
            int ascii = (int) ch;

            if(ascii>=48 && ascii<=57){
                val.push(ascii-48);
            }
            else if(ch == '('){
                op.push(ch);
            }
            else if(ch == ')'){
                while (!op.isEmpty() && op.peek() != '('){
                    process(val, op);
                }
                op.pop();
            }
            else{
                while (!op.isEmpty() && precedence(op.peek()) >= precedence(ch)){
                    process(val, op);
                }
                op.push(ch);
            }
        }
        while(!op.isEmpty()){
            process(val, op);
        }
        System.out.print(val.pop());
    }
}
