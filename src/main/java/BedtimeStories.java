
    import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

    public class BedtimeStories {
        public static void main(String[] args) {
            // Your code from the previous message goes here!
            Scanner userInput = new Scanner(System.in);

            System.out.print("Enter the name of a story: ");
            String fileName = userInput.nextLine();

            try (BufferedReader reader = new BufferedReader(new FileReader("src/main/resources/"+fileName))) {
                String line;
                int lineNumber = 1;

                while ((line = reader.readLine()) != null) {
                    System.out.println(lineNumber + ". " + line);
                    lineNumber++;
                }
            } catch (IOException e) {
                System.out.println("Could not find the file. Check the name!");
            }
        }
    }