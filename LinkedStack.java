package towerofhanoi;

import stack.StackInterface;
import java.util.EmptyStackException;

/**
 * Implementation of LinkedStack for future use in the project
 * 
 * @param <T>
 * 
 * @author kausthav gutha
 * @version Oct 18, 2025
 */
public class LinkedStack<T> implements StackInterface<T> {
    private class Node {
        private T data;
        private Node next;

        public Node(T data) {
            this.data = data;
        }


        public Node(T data, Node next) {
            this(data);
            this.next = next;
        }


        public Node getNextNode() {
            return next;
        }


        @SuppressWarnings("unused")
        public void setNextNode(Node node) {
            this.next = node;
        }


        public T getData() {
            return data;
        }
    }

    private Node firstNode;
    private int size;

    // ----------------------------------------------------------
    /**
     * Create a new LinkedStack object.
     */
    public LinkedStack() {
        firstNode = null;
        size = 0;
    }


    @Override
    public void push(T entry) {
        Node newNode = new Node(entry, firstNode);
        firstNode = newNode;
        size++;
    }


    @Override
    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        T data = firstNode.getData();
        firstNode = firstNode.getNextNode();
        size--;
        return data;
    }


    @Override
    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return firstNode.getData();
    }


    @Override
    public boolean isEmpty() {
        return firstNode == null;
    }


    @Override
    public void clear() {
        firstNode = null;
        size = 0;
    }


    // ----------------------------------------------------------
    /**
     * returns the current size of the linked stack.
     * 
     * @return size
     */
    public int size() {
        return size;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node current = firstNode;
        while (current != null) {
            sb.append(current.getData());
            current = current.getNextNode();
            if (current != null) {
                sb.append(", ");
            }
        } 
        sb.append("]");
        return sb.toString();
    }

}
