public class Stack implements DataStructure
{
    private int top;
    private static final int maxSize=20;
    private int[] array;

    public Stack()
    {
        top=-1;
        array=new int[maxSize];
    }

    public void insert(int value)
    {
        if(top==maxSize-1)
        {
            System.out.println("Stack overflow");
        }
        else
        {
            array[++top]=value;
            System.out.println(value+" pushed to stack");
        }
    }

    public void delete()
    {
        if(top<0)
        {
            System.out.println("Stack underflow");
        }
        else
        {
            int temp=array[top--];
            System.out.println(temp+" popped from stack");
        }
    }

    public void display()
    {
        if(top<0)
        {
            System.out.println("Stack is empty");
        }
        else
        {
            System.out.println("Elements in stack: ");
            for(int i=0;i<=top;i++)
            {
                System.out.print(array[i]+" ");
            }
            System.out.println();
        }
    }
}