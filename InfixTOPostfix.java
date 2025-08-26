import java.util.Scanner;
import java.util.Stack;

public class InfixTOPostfix {
    // Function to check if a character is an operator
    private static boolean isOperator(char ch) {
        return (ch == '+' || ch == '-' || ch == '*' || ch == '/' || ch =='^' || ch == '$');
    }

    // Function to get the precedence of an operator
    private static int getPrecedence(char ch) {
        if (ch == '+' || ch == '-')
            return 1;
        else if (ch == '*' || ch == '/')
            return 2;
        else if(ch == '^' || ch =='$')
           return 3;
        return 0;
    }

    // Function to convert infix expression to postfix expression
    private static String infixToPostfix(String infix) {
        StringBuilder postfix = new StringBuilder();
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < infix.length(); i++) {
            char currentChar = infix.charAt(i);

            if (currentChar == ' ' || currentChar == '\t') {
                // Ignore spaces and tabs
                continue;
            } else if (Character.isDigit(currentChar) || Character.isLetter(currentChar)) {
                // If operand, add it to the postfix expression
                postfix.append(currentChar);
            } else if (isOperator(currentChar)) {
                // If operator, pop and add operators from the stack to the postfix expression
                while (!stack.isEmpty() && getPrecedence(stack.peek()) >= getPrecedence(currentChar)) {
                    postfix.append(stack.pop());
                }
                stack.push(currentChar);
            } else if (currentChar == '(') {
                // If left parenthesis, push it onto the stack
                stack.push(currentChar);
            } else if (currentChar == ')') {
                // If right parenthesis, pop and add operators from the stack to the postfix expression
                while (!stack.isEmpty() && stack.peek() != '(') {
                    postfix.append(stack.pop());
                }
                // Pop the left parenthesis from the stack
                stack.pop();
            }
        }

        // Pop any remaining operators from the stack to the postfix expression
        while (!stack.isEmpty()) {
            postfix.append(stack.pop());
        }

        return postfix.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter infix expression: ");
        String infix = scanner.nextLine();

        String postfix = infixToPostfix(infix);

        System.out.println("Postfix expression: " + postfix);
    }
}


