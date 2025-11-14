import java.util.Scanner;

public class Palindrome
{
    public static void main(String[] args)
    {
        String str,rev="";
        int i,length;
        System.out.println("Enter the string: ");
        Scanner scan=new Scanner(System.in);
        str=scan.nextLine();
        length=str.length();
        for(i=length-1;i>=0;i--)
        {
            rev = rev + str.charAt(i);
        }
        if(str.equalsIgnoreCase(rev))
        {
            System.out.println(str+" is a palindrome");
        }
        else
        {
            System.out.println(str+" is not a palindrome");
        }
    }
}