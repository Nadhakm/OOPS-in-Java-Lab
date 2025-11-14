class exception
{
    private static int sum(int num)
    {
        int sum=0;
        for(int i=1;i<=num;i++)
        {
            sum+=i;
        }
        return sum;
    }

    public static void checkNum(int n) throws InvalidNumberException
    {
         if(n<=0)
        {
            throw new InvalidNumberException(n);
        }
    }

    public static void main(String[] args)
    {
        int number=Integer.parseInt(args[0]);

        try
        {
            exception.checkNum(number);
            int result=sum(number);
            int average=result/number;
            System.out.println(average);
        }
        catch(InvalidNumberException e)
        {
                System.out.println("Cannot calculate sum of non-natural numbers");
        }
    }
}

class InvalidNumberException extends Exception 
{
    public InvalidNumberException(int nonNaturalNum)
    {
        super("Invalid number: "+nonNaturalNum);
    }
}

