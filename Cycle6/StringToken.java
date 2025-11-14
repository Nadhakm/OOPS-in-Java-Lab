import java.util.StringTokenizer;
import java.io.*;

public class StringToken
{
    public static void main(String[] args) 
    {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        try 
        {
            System.out.print("Enter a line of integers: ");
            String inputLine = reader.readLine();

            StringTokenizer tokenizer = new StringTokenizer(inputLine);

            int sum = 0;
            while (tokenizer.hasMoreTokens()) 
            {
                String token = tokenizer.nextToken();
                int number = Integer.parseInt(token);
//                System.out.println("Integer: " + number);
                sum += number;
            }
            System.out.println("Sum of integers: " + sum);

        } 
        catch (IOException e) 
        {
            e.printStackTrace();
        }
    }
}
