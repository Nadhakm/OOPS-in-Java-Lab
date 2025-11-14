import java.io.*;

public class FileHandling 
{
    public static void main(String[] args) 
    {
        BufferedReader buffreader = new BufferedReader(new InputStreamReader(System.in));

        try 
        {
            System.out.print("Enter the name of the file: ");
            String nameOfFile = buffreader.readLine();

            System.out.print("Enter text to write to the file: ");
            String text = buffreader.readLine();

            FileWriter writer = new FileWriter(nameOfFile);
            System.out.println("Writing to file: " + nameOfFile);
            writer.write(text);
            writer.close();

            FileReader reader = new FileReader(nameOfFile);
            System.out.println("Reading from file: " + nameOfFile);

            int unit;
            while ((unit = reader.read()) != -1) 
            {
                System.out.print((char) unit);
            }
            System.out.println("\nFile read");
            reader.close();
        } 
        catch (IOException e) 
        {
            e.printStackTrace();
        }
    }
}