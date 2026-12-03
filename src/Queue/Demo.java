package Queue;

import java.util.ArrayDeque;
import java.util.Deque;

public class Demo {
    public static void main(String[] args)
    {
        // create queue;
        Deque<Integer> queue = new ArrayDeque<>();
        // if add in queue
        queue.offer(10);// new element add kerne main
        queue.offer(20);
        queue.offer(30);
        System.out.println(queue);
        System.out.println(queue.size());// count size
        System.out.println(queue.peek()); // front element mo return kerne main
        System.out.println(queue.poll()); // remove and return kerme main
        System.out.println(queue.isEmpty());


    }
}
