import java.io.*;

public class CopyFile 
{
    public static void main(String[] args) 
    {
        BufferedReader buffreader = new BufferedReader(new InputStreamReader(System.in));

        try 
        {
            System.out.print("Enter the name of file to be copied from: ");
            String inputFileName = buffreader.readLine();

            FileReader reader = new FileReader(inputFileName);
            StringBuilder content = new StringBuilder();
            int unit;
            while ((unit = reader.read()) != -1) 
            {
                content.append((char) unit);
            }
            reader.close();

            System.out.print("Enter the name of the new file: ");
            String newFileName = buffreader.readLine();

            FileWriter writer = new FileWriter(newFileName);
            BufferedWriter bufferedWriter = new BufferedWriter(writer);
            bufferedWriter.write(content.toString());
            bufferedWriter.close();

            reader = new FileReader(newFileName);
            System.out.println("Contents of " + newFileName + ":");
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
