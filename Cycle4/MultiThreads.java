import java.util.*;

class RandomNumberGenerator extends Thread 
{
    private static boolean isRunning=true;
    public static void stopRunning()
    {
        isRunning=false;
    }

    public void run() 
    {
        Random random=new Random();
        while (isRunning) 
        {
            int randomNumber = random.nextInt(100);
            System.out.println("Generated Number: " + randomNumber);

            if (randomNumber % 2 == 0) 
            {
                SquareCalculator squareCalculator = new SquareCalculator(randomNumber);
                squareCalculator.start();
            } 
            else 
            {
                CubePrinter cubePrinter = new CubePrinter(randomNumber);
                cubePrinter.start();
            }

            try 
            {
                Thread.sleep(1000);
            } 
            catch (InterruptedException e) 
            {
                System.out.println(e);
            }
        }
    }
}

class SquareCalculator extends Thread 
{
    private int number;

    public SquareCalculator(int number) 
    {
        this.number = number;
    }

    public void run() 
    {
        int square = number * number;
        System.out.println("Square of " + number + ": " + square);
    }
}

class CubePrinter extends Thread 
{
    private int number;

    public CubePrinter(int number) 
    {
        this.number = number;
    }

    public void run() 
    {
        int cube = number * number * number;
        System.out.println("Cube of " + number + ": " + cube);
    }
}

public class MultiThreads 
{
    public static void main(String[] args) 
    {
        RandomNumberGenerator randomNumberGenerator = new RandomNumberGenerator();
        randomNumberGenerator.start();

        try
        {
            Thread.sleep(10000);
        }
        catch(InterruptedException e)
        {
            System.out.println(e);
        }

        RandomNumberGenerator.stopRunning();
    }
}
