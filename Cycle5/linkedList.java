import java.io.*;

class Node
{
    int data;
    Node prev;
    Node next;

    public Node(int data)
    {
        this.data=data;
        this.prev=null;
        this.next=null;
    }
}

class DoublyLinkedList
{
    Node head;
    Node tail;

    public DoublyLinkedList()
    {
        this.head=null;
        this.tail=null;
    }

    public void insert(int element)
    {
        Node newnode=new Node(element);

        if(head==null)
        {
            head=newnode;
            tail=newnode;
        }
        else
        {
            tail.next=newnode;
            newnode.prev=tail;
            tail=newnode;
        }
    }

    public void delete(int element)
    {
        if(head==null)
        {
            System.out.println("List is empty");
            return;
        }

        Node current=head;
        while(current!=null && current.data!=element)
        {
            current=current.next;
        }

        if(current==null)
        {
                System.out.println("Element not found");
                return;
        }

        if(current==head)
        {
            head=current.next;
            head.prev=null;
        }
        else if(current==tail)
        {
            tail=current.prev;
            tail.next=null;
        }
        else
        {
            current.prev.next=current.next;
            current.next.prev=current.prev;
        }
    }

    public void display()
    {
        if(head==null)
        {
            System.out.println("List empty");
        }

        Node current= head;
        while(current!=null)
        {
            System.out.print(current.data + " ");
            current=current.next;
        }
    }
}

public class linkedList 
{
    public static void main(String[] args)
    {
        DoublyLinkedList list=new DoublyLinkedList();

        try
        {
        BufferedReader reader=new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter element: ");
        int element1=Integer.parseInt(reader.readLine());
        list.insert(element1);

        System.out.print("Enter element: ");
        int element2=Integer.parseInt(reader.readLine());
        list.insert(element2);

        System.out.print("Enter element: ");
        int element3=Integer.parseInt(reader.readLine());
        list.insert(element3);

        System.out.print("Enter element: ");
        int element4=Integer.parseInt(reader.readLine());
        list.insert(element4);

        System.out.println("Elements in the Doubly Linked List: ");
        list.display();
        System.out.println();

        System.out.println("Delete element: ");
        int deleteElement=Integer.parseInt(reader.readLine());
        list.delete(deleteElement);

        System.out.println("Elements in the Doubly Linked List: ");
        list.display();
        System.out.println();
        }
        catch(IOException e)
        {
            System.out.println("Exception caught");
        }
    }
}