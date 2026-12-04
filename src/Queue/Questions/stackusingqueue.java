package Queue.Questions;

import java.util.LinkedList;
import java.util.Queue;

public class stackusingqueue {
    Queue<Integer> q1;
   // Queue<Integer> q2;

    public stackusingqueue() {
        q1 = new LinkedList<>();
        //q2 = new LinkedList<>();

    }

    public void push(int x)
    {
//      // insert kerne hain eleemnt ko q2 main;
//        q2.offer(x);
//        // shiift all eleemnt from q1 to q2;
//
//        while(!q1.isEmpty())
//        {
//            q2.offer(q1.poll());
//        }
//        // swap q1 and q1;
//        Queue<Integer> temp = q1;
//        q1 = q2;
//        q2 = temp;



        // for single queue solution
        q1.offer(x);
        int n =  q1.size()-1;

        for(int i = 1;i<n;i++)
        {
            int value = q1.poll();
            q1.offer(value);
        }
    }
    public int pop()
    {
        return q1.poll();
    }
    public int top()
    {
        return q1.peek();

    }
    public boolean isEmpty()
    {
        return q1.isEmpty();
    }
    public static void main(String[] args)
    {
        stackusingqueue st = new stackusingqueue();

        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);

        //System.out.println(st);
        System.out.println(st.top());
        System.out.println(st.top());
        System.out.println(st.pop());
        System.out.println(st.top());
    }
}
