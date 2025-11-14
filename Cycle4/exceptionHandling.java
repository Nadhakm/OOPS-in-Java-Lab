import java.util.Scanner;

class EvenException extends Exception
{
    public String toString()
    {
        return "EvenException";
    }
}

class OddException extends Exception
{
    public String toString()
    {
        return "OddException";
    }
}

public class exceptionHandling
{
    public static void checkNum(int n) throws EvenException,OddException
    {
        if(n%2==0)
        {
            throw new EvenException();
        }
        else
        {
            throw new OddException();
        }
    }

    public static void main(String[] args)
    {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter an integer: ");
        int num=scan.nextInt();

        try
        {
            checkNum(num);
        }
        catch(EvenException a)
        {
            System.out.println("Caught "+a);
        }
        catch(OddException b)
        {
            System.out.println("Caught "+b);
        }
        finally
        {
            System.out.println("Code executed");
        }
    }
}