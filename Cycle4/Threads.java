import java.lang.Thread;
import java.util.Scanner;

class flagvariable
{
    static int num;
    static boolean numgenerated;
    static boolean squarecalculated;
    static boolean cubecalculated;
}

class Thread1 extends Thread
{
    public void run()
    {
        Scanner scan=new Scanner(System.in);
        int number=scan.nextInt();
        while(true)
        {
            while(!flagvariable.numgenerated)
            {
                flagvariable.num=0;
                flagvariable.numgenerated=false;
            }
        }
    }
}

class Thread2 extends Thread
{
    public void run()
    {
        while(true)
        {
            while(flagvariable.numgenerated || flagvariable.squarecalculated)
            {
                int square=flagvariable.num*flagvariable.num;
                System.out.println("Square of "+flagvariable.num+" is "+square);
                flagvariable.squarecalculated=true;
            }
        }
    }
}

class Thread3 extends Thread
{
    public void run()
    {
        while(true)
        {
            while(flagvariable.numgenerated || flagvariable.cubecalculated)
            {
                int cube=flagvariable.num*flagvariable.num*flagvariable.num;
                System.out.println("Cube of "+flagvariable.num+" is "+cube);
                flagvariable.cubecalculated=true;
            }
        }
    }
}

public class Threads 
{
    public static void main(String[] args)
    {
        Scanner scan=new Scanner(System.in);

        Thread1 t1=new Thread1();
        Thread2 t2=new Thread2();
        Thread3 t3=new Thread3();

        flagvariable.num=0;
        flagvariable.numgenerated=false;
        flagvariable.squarecalculated=false;
        flagvariable.cubecalculated=false;
         
        t1.start();
        t2.start();
        t3.start();

    }
}