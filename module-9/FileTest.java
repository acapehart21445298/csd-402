import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class FileTest {

    public static void main(String[] args) {

// Create a file reference and random number generator
File file = new File("data.file");
Random random = new Random();

try {
    // Open the file in append mode
    FileWriter writer = new FileWriter(file, true);

    // Generate and write 10 random integers
    for (int i = 0; i < 10; i++) {
        int number = random.nextInt(100) + 1;
        writer.write(number + " ");
    }

    // Close the file
    writer.close();

    System.out.println("10 random numbers have been added to the file.");

} catch (IOException e) {
    System.out.println("An error occurred while writing to the file.");
}

// Reopen the file and display its contents
try {
    Scanner reader = new Scanner(file);

    System.out.println("\nNumbers stored in data.file:");

    while (reader.hasNextInt()) {
        System.out.print(reader.nextInt() + " ");
    }

    reader.close();
    System.out.println();

} catch (IOException e) {
    System.out.println("An error occurred while reading the file.");
}

    }
}