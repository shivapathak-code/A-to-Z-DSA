package Queue.Questions;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class reverseFirstKQueue {

    public static Queue<Integer> reverseFirstK(Queue<Integer> q, int k) {

        int n = q.size();

        if(k > n)
        {
            return q;
        }

        Deque<Integer> st = new ArrayDeque<>();

        for(int i = 1;i<=k;i++)
        {
            int element = q.poll();
            st.push(element);
        }

        while(!st.isEmpty())
        {
            int element = st.peek();
            st.pop();
            q.offer(element);

        }

        // ab n-k element ko q ke last main add kerna hain ;

        for(int i = 1;i<=n-k;i++)
        {
            int element = q.poll();
            q.offer(element);
        }

        return q;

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

        reverseFirstK(queue , 3);
        System.out.println();

        System.out.print("reverse K queue " + queue + " ");
    }
}
