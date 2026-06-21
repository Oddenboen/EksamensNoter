package Opgaver.Stack;

import java.util.NoSuchElementException;

public class NodeStack implements StackI {

    private Node top;
    private int counter = 0;

    @Override
    public void push(Object element) {
        if (top == null) {
            top = new Node();
            top.data = element;
        } else {
            Node newTop = new Node();
            newTop.data = element;
            newTop.next = top;
            top = newTop;
        }
        counter++;
    }

    @Override
    public Object pop() {
        if (top == null)
            throw new NoSuchElementException("The stack is empty");

        Object returnData = top.data;
        top = top.next;
        counter--;
        return returnData;
    }

    @Override
    public Object peek() {
        if (top == null) {
            throw new NoSuchElementException("The stack is empty");
        }
        return top.data;
    }

    @Override
    public int size() {
        return counter;
    }

    @Override
    public boolean isEmpty() {
        if (top == null) {
            return true;
        }
        return false;
    }

    private class Node {
        public Object data;
        public Node next;
    }
}
