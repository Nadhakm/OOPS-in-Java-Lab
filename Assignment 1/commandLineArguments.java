class commandLineArguments
{
    public static void main(String[] args)
    {
        int startingNum=Integer.parseInt(args[0]);
        int endingNum=Integer.parseInt(args[1]);
        System.out.println("Palindome numbers between "+startingNum+" and "+endingNum+" are : ");
        checkPalindrome(startingNum,endingNum);
    }

    private static void checkPalindrome(int start,int end)
    {
        for(int i=start;i<=end;i++)
        {
            if(isPalindrome(i))
            {
                System.out.println(i);
            }
        }
    }



    private static boolean isPalindrome(int number)
    {
        int originalNum=number;
        int reversedNum=0;

        while(number>0)
        {
            int digit=number%10;
            reversedNum=reversedNum*10+digit;
            number/=10;
        }
        return originalNum==reversedNum;
    }
}    


