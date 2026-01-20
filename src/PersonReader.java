import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class PersonReader {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("PersonReader - display records from a file.");
        String filename = SafeInput.getNonZeroLenString(in, "Enter input filename (e.g., PersonTestData.txt)");

        int lineNum = 0;
        int good = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                lineNum++;
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split(",");
                if (parts.length != 5) {
                    System.out.println("Line " + lineNum + ": malformed record -> " + line);
                    continue;
                }
                String id = parts[0].trim();
                String first = parts[1].trim();
                String last = parts[2].trim();
                String title = parts[3].trim();
                String yobStr = parts[4].trim();
                try {
                    int yob = Integer.parseInt(yobStr);
                    System.out.printf("%-8s %-12s %-12s %-8s %4d%n", id, first, last, title, yob);
                    good++;
                } catch (NumberFormatException ex) {
                    System.out.println("Line " + lineNum + ": invalid year -> " + yobStr);
                }
            }
            System.out.println("\nRecords displayed: " + good);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
