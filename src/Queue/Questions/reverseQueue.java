package Queue.Questions;

import java.util.LinkedList;
import java.util.Queue;

public class reverseQueue {

    public static void reversehelper(Queue<Integer> q)
    {
        if(q.isEmpty())
        {
            return;
        }
        // ek case main solve karunga
        // baaki recursion sambhal lega;

        int frontElement = q.poll();
        reversehelper(q);
        q.offer(frontElement);
    }
    public static void reverseQueue(Queue<Integer> q) {

        reversehelper(q);
    }
    public static void main(String[] args)
    {
        Queue<Integer> q = new LinkedList<>();

        q.offer(10);
        q.offer(20);
        q.offer(30);
        q.offer(40);
        q.offer(50);

        System.out.println("Original Queue: " + q);

        reverseQueue(q);

        System.out.println("Reversed Queue: " + q);
    }
}
