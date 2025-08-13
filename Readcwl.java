import java.util.StringTokenizer;
import java.io.*;

public class Readcwl 
{

    public static void main(String[] args) 
	{
        String filePath = args[0];
        int totalChars = 0;
        int totalWords = 0;
        int totalLines = 0;

        try (FileInputStream fis = new FileInputStream(filePath);
             BufferedReader reader = new BufferedReader(new InputStreamReader(fis))) {

            String line;
            while ((line = reader.readLine()) != null) {
                totalLines++;
                totalChars += line.length(); // Count characters in the line

                // Use StringTokenizer to count words
                StringTokenizer tokenizer = new StringTokenizer(line);
                totalWords += tokenizer.countTokens(); // Count tokens (words)
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        // Display results
        System.out.println("Total Lines: " + totalLines);
        System.out.println("Total Words: " + totalWords);
        System.out.println("Total Characters: " + totalChars);
    }
}
