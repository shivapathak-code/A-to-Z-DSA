package Queue.Questions;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class QueueusingStack {

    Stack<Integer> st1;
    Stack<Integer> st2;
    public QueueusingStack() {
        st1 = new Stack<>();
        st2 = new Stack<>();

    }

    public void push(int x)
    {
        while(!st1.isEmpty())
        {
            int topElement = st1.peek();
            st1.pop();
            st2.push(topElement);
        }
        st1.push(x);

        while(!st2.isEmpty())
        {
            int topElement = st2.peek();
            st2.pop();
            st1.push(topElement);
        }
    }
    public int pop()
    {
        return st1.pop();
    }
    public int top()
    {
        return st1.peek();

    }
    public boolean isEmpty()
    {
        return st1.isEmpty();
    }
    public static void main(String[] args)
    {
        QueueusingStack queue = new QueueusingStack();

        queue.push(10);
        queue.push(20);
        queue.push(30);

        System.out.println(queue.top());
        System.out.println(queue.pop());
        System.out.println(queue.top());
    }
}
