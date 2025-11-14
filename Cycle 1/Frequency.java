import java.util.Scanner;

class Frequency
{
    public static void main(String[] args)
    {
        String str;
        int count=0,length;
        char ch;
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the string: ");
        str=scan.nextLine();
        length=str.length();
        System.out.println("Enter character: ");
        ch=scan.next().charAt(0);
        for(int i=0;i<length-1;i++)
        {
            if(ch==str.charAt(i))
            {
                count++;
            }
        }
        System.out.println("Frequency="+count);
    }
}