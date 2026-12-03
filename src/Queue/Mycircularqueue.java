package Queue;

public class Mycircularqueue {

    int arr[];
    int front;
    int rear;
    int size;
    int capacity;

    public Mycircularqueue(int n)
    {
        arr = new int[n];
        capacity = n;
        size = 0;
        front = 0;
        rear = -1;
    }
    // insert at rear;
    public boolean enqueue(int x)
    {
        if(isFull())
        {
            return false;
        }
        else
        {
            rear = (rear+1) % capacity;
            arr[rear] = x;
            size++;
            return true;
        }
    }
    public int dequeue()
    {
        if(isEmpty())
        {
            return -1;
        }
        else
        {
            int removedvalue = arr[front];
            arr[front] = -1;
            front = (front+1) & capacity;
            size--;
            return removedvalue;
        }
    }
    public int getFront()
    {
        if(isEmpty())
        {
            return -1;
        }
        else
        {
            return arr[front];
        }
    }
    public int getRear()
    {
        if(isEmpty())
        {
            return -1;
        }
        else
        {
            return arr[rear];
        }
    }
    public  int getSize()
    {
        return this.size;
    }
    public boolean isEmpty()
    {
        if(size == 0)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
    public boolean isFull()
    {
        if(size == capacity)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    public static void main(String[] args)
    {
        Myqueue q = new Myqueue(3);

        System.out.println(q.enqueue(10));
        System.out.println(q.enqueue(20));
        System.out.println(q.enqueue(30));

        System.out.println("front "+ q.getFront());
        System.out.println("rear "+ q.getRear());
        System.out.println("size "+ q.getSize());

        System.out.println("removed "+ q.dequeue());

        System.out.println(q.enqueue(40));

        System.out.println("front "+ q.getFront());
        System.out.println("rear "+ q.getRear());
        System.out.println("size "+ q.getSize());

        System.out.println("Is Empty "+ q.isEmpty());
        System.out.println("Is Full "+ q.isFull());


    }
}
