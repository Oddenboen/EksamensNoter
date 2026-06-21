package Opgaver.Generics.queue;

import Opgaver.Generics.snacks.Snack;

import java.util.NoSuchElementException;

public class Queue<T extends Snack> {

    private Node head;
    private Node tail;
    private int currentSize = 0;

    public void enqueue(T element) {
        Node node = new Node();
        node.data = element;
        if (head == null) {
            head = node;
        } else {
            tail.next = node;
        }
        tail = node;

        currentSize++;
    }

    public T dequeue() {
        if (head == null) {
            throw new NoSuchElementException("The queue is empty");
        }
        if (head == tail) {
            T retunData = head.data;
            head = null;
            tail = null;
            currentSize--;
            return retunData;
        }
        T returnData = head.data;
        head = head.next;
        currentSize--;
        return returnData;
    }

    public int size() {
        return currentSize;
    }

    public boolean isEmpty() {
        return currentSize == 0;
    }

    private class Node {
        public T data;
        public Node next;
    }
}
