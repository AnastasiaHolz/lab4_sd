import java.io.*;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class App {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Processing Java file ===");

        System.out.print("Enter the path to the Java file: ");
        String inputFilePath = scanner.nextLine();

        System.out.print("Enter the path to save the result: ");
        String outputFilePath = scanner.nextLine();

        StringBuilder content = new StringBuilder();

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFilePath))) {

            String line;

            System.out.println("\nReading file...");

            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }

            System.out.println("File read successfully.");

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        String text = content.toString();


        System.out.println("\nSearching for 'public' words...");

        int publicCount = 0;

        Pattern publicPattern = Pattern.compile("\\bpublic\\b");
        Matcher publicMatcher = publicPattern.matcher(text);

        while (publicMatcher.find()) {
            publicCount++;
        }

        text = publicMatcher.replaceAll("private");

        System.out.println("Found and replaced " + publicCount + " 'public' words.");


        System.out.println("\nSearching for multiline comments...");

        Pattern commentPattern = Pattern.compile("/\\*(.*?)\\*/", Pattern.DOTALL);
        Matcher commentMatcher = commentPattern.matcher(text);

        StringBuffer result = new StringBuffer();

        int commentCount = 0;

        while (commentMatcher.find()) {

            commentCount++;

            String commentText = commentMatcher.group(1);

            String[] lines = commentText.split("\\R");

            StringBuilder newComment = new StringBuilder();

            for (String l : lines) {

                l = l.trim();

                if (!l.isEmpty()) {
                    newComment.append("// ").append(l).append("\n");
                }
            }

            commentMatcher.appendReplacement(result,
                    Matcher.quoteReplacement(newComment.toString()));
        }

        commentMatcher.appendTail(result);

        System.out.println("Changed " + commentCount + " multiline comments.");


        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFilePath))) {

            writer.write(result.toString());

            System.out.println("\nResult successfully written to file:");
            System.out.println(outputFilePath);

        } catch (IOException e) {

            System.out.println("Error writing to file: " + e.getMessage());
        }

        scanner.close();

        System.out.println("\nProgram execution completed.");
    }
}
