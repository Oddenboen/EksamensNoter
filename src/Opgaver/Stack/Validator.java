package Opgaver.Stack;

import java.util.NoSuchElementException;

public class Validator {
    public static void main(String[] args) {
        String shouldBeTrue = "(3+{5{99{*}}[23[{67}67]]})";
        String shouldBeFalse = "(}){";
        String empty ="";

        System.out.println(validateBrackets(shouldBeTrue));
        System.out.println(validateBrackets(shouldBeFalse));
        System.out.println(validateBrackets(empty));
    }

    private static Node top;

    public static boolean validateBrackets (String expression) {
        char[] charArr = expression.toCharArray();

        for (char c : charArr) {
            if (c == '(' || c == '{' || c == '[') {
                push(c);
            } else if (c == ')' || c == '}' || c == ']') {
                char open = pop();
                if (!matches(open, c)) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean matches(char open, char close) {
        return (open == '(' && close == ')') ||
                (open == '{' && close == '}') ||
                (open == '[' && close == ']');
    }

    public static void push(char element) {
        if (top == null) {
            top = new Node();
            top.data = element;
        } else {
            Node newTop = new Node();
            newTop.data = element;
            newTop.next = top;
            top = newTop;
        }

    }

    public static char pop() {
        if (top == null)
            throw new NoSuchElementException("The stack is empty");

        char returnData = top.data;
        top = top.next;
        return returnData;
    }

    private static class Node {
        public char data;
        public Node next;
    }
}
