public class Queue implements DataStructure
{
    private int front,rear,size;
    private static final int maxSize=20;
    private int[] array;

    public Queue()
    {
        front=rear=-1;
        size=0;
        array=new int[maxSize];
    }

    public void insert(int value)
    {
        if(rear==maxSize-1)
        {
            System.out.println("Queue overflow");
        }
        else
        {
            if(front==-1)
            {
                front=0;
            }
            array[++rear]=value;
            size++;
            System.out.println(value+" enqueued to queue");
        }
    }

    public void delete()
    {
        if(front==-1)
        {
            System.out.println("Queue underflow");
        }
        else
        {
            int temp=array[front];
            if(front==rear)
            {
                front=rear=-1;
            }
            else
            {
                front++;
            }
            size--;
            System.out.println(temp+" dequeued from queue");
        }
    }

    public void display()
    {
        if(front==-1)
        {
            System.out.println("Queue is empty");
        }
        else
        {
            System.out.println("Elements in queue: ");
            for(int i=front;i<=rear;i++)
            {
                System.out.println(array[i]+" ");
            }
            System.out.println();
        }
    }
}