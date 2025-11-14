import java.io.*;

public class FileWriteExample {
    public static void main(String[] args) {
        // Define the file name
        String fileName = "MyFile.txt";

        // Define the statement
        String statement = "This is the University Exam for OOP. This is a program to illustrate the use of files.";

        try {
            // Create a FileWriter object with the given file name
            FileWriter fileWriter = new FileWriter(fileName);

            // Wrap the FileWriter with BufferedWriter for efficient writing
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            // Split the statement into sentences
            String[] sentences = statement.split("\\. ");

            // Write each sentence to the file with a new line
            for (String sentence : sentences) {
                bufferedWriter.write(sentence);
                bufferedWriter.newLine(); // Add a new line after each sentence
            }

            // Close the BufferedWriter to flush and close the file
            bufferedWriter.close();

            System.out.println("File '" + fileName + "' created and written successfully.");

        } catch (IOException e) {
            System.err.println("Error writing to the file: " + e.getMessage());
        }
    }
}
