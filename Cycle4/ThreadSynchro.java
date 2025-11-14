import java.util.Scanner;
import java.lang.Thread;

class Numbers
{
    private int count=2;

    synchronized public void printEven(int even)
    {
        while(count!=1)
        {
            try
            {
                wait();
            }
            catch(Exception e)    
            {
                System.out.println(e);
            }
        }
        System.out.println(even);
        count=2;
        notify();       
    }

    synchronized public void printOdd(int odd)
    {
        while(count!=2)
        {
            try
            {
                wait();
            }
            catch(Exception e)    
            {
                System.out.println(e);
            }
        }
        System.out.println(odd);
        count=1;
        notify();       
    }
}

class EvenNumbers extends Thread
{
    private Numbers numbers;

    public EvenNumbers(Numbers numbers)
    {
        this.numbers=numbers;
    }
    public void run()
    {
        for(int i=2;i<=20;i=i+2)
        {
            numbers.printEven(i);
        }
    }
}

class OddNumbers extends Thread
{
    private Numbers numbers;

    public OddNumbers(Numbers numbers)
    {
        this.numbers=numbers;
    }
    public void run()
    {
        for(int i=1;i<=20;i=i+2)
        {
            numbers.printOdd(i);
        }
    }
}

public class ThreadSynchro
{
    public static void main(String[] args)
    {
        Numbers numbers=new Numbers();
        EvenNumbers e=new EvenNumbers(numbers);
        OddNumbers o=new OddNumbers(numbers);
        
        e.start();
        o.start();

        try
        {
            e.join();
            o.join();
        }
        catch(InterruptedException ex)
        {
            System.out.println(ex);
        }
    }
}