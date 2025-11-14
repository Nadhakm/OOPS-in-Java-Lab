import java.util.Scanner;

class Table
{
    synchronized public void printTable(int n)
    {
        for(int i=1;i<=10;i++)
        {
            System.out.println(n*i);
        }

        try
        {
            Thread.sleep(1000);
        }
        catch(Exception e)    
        {
            System.out.println(e);
        }
    }
}

class FirstThread extends Thread
{
    Table t;
    int num;

    FirstThread(Table t,int num)
    {
        this.t=t;
        this.num=num;
    }

    public void run()
    {
        t.printTable(num);
    }
}

class SecondThread extends Thread
{
    Table t;
    int num;

    SecondThread(Table t,int num)
    {
        this.t=t;
        this.num=num;
    }

    public void run()
    {
        t.printTable(num);
    }
}

public class Synchronisation
{
    public static void main(String[] args)
    {
        Scanner scan=new Scanner(System.in);

        System.out.println("Enter an integer: ");
        int number1=scan.nextInt();
        System.out.println("Enter another digit: ");
        int number2=scan.nextInt();

        Table table=new Table();
        FirstThread t1=new FirstThread(table,number1);
        SecondThread t2=new SecondThread(table,number2);

        System.out.println();
        t1.start();
        t2.start();
    }
}