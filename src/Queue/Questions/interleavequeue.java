package Queue.Questions;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class interleavequeue {
    public static  void rearrangeQueue(Queue<Integer> q) {

        Deque<Integer> q2 = new LinkedList<>();

        int fullLength = q.size();
        int halfLength = q.size()/2;

        for(int i = 1;i<=halfLength;i++)
        {
            int element = q.poll();
            q2.offer(element);
        }

        // ab combine interleave ker dena hain
        // dono queue ko ;

        for(int i = 1;i<=halfLength;i++)
        {
            q.offer(q2.poll());
            q.offer(q.poll());
        }

    }

    public static void main(String[] args)
    {
        Deque<Integer> queue = new ArrayDeque<>();
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        queue.offer(40);
        queue.offer(50);

        System.out.print("original queue " + queue + " ");

        rearrangeQueue(queue);
        System.out.println();

        System.out.print("reverse K queue " + queue + " ");
    }
}
