





public class DataStructureMain
{
    public static void main(String[] args)
    {
        Stack stack=new Stack();

        stack.insert(10);
        stack.insert(20);
        stack.insert(30);

        stack.display();

        stack.delete();
        stack.display();

        Queue queue=new Queue();

        queue.insert(10);
        queue.insert(20);
        queue.insert(30);

        queue.display();
        
        queue.delete();
        queue.display();
    }
}