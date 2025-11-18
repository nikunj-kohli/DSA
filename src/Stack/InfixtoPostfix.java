package Stack;

import java.util.Scanner;
import java.util.Stack;

public class InfixtoPostfix {

    public static int precedence(char ch) {
        if (ch == '+' || ch == '-') return 1;
        if (ch == '*' || ch == '/') return 2;
        return 0;
    }

    public static void process(Stack<String> val, Stack<Character> op) {
        String v2 = val.pop();
        String v1 = val.pop();
        char opr = op.pop();

        String res = v1 + v2 + opr;  // Operator comes after operands
        val.push(res);
    }

    public static String infixToPostfix(String infix) {
        Stack<String> val = new Stack<>();
        Stack<Character> op = new Stack<>();

        for (int i = 0; i < infix.length(); i++) {
            char ch = infix.charAt(i);

            if (Character.isDigit(ch)) {
                val.push(String.valueOf(ch));
            } else if (ch == '(') {
                op.push(ch);
            } else if (ch == ')') {
                while (!op.isEmpty() && op.peek() != '(') {
                    process(val, op);
                }
                op.pop();
            } else {
                while (!op.isEmpty() && precedence(op.peek()) >= precedence(ch)) {
                    process(val, op);
                }
                op.push(ch);
            }
        }
        while (!op.isEmpty()) {
            process(val, op);
        }
        return val.pop();
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String infix = in.nextLine();
        System.out.print(infixToPostfix(infix));
    }
}
