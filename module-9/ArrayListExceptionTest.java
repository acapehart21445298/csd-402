import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExceptionTest {

    public static void main(String[] args) {

        ArrayList<String> movies = new ArrayList<>();

// Add 10 movie titles to the ArrayList
movies.add("The Martian");
movies.add("Halloweentown II: Kalabar's Revenge");
movies.add("Toothless");
movies.add("The Long, Long Trailer");
movies.add("Back to the Future Part II");
movies.add("The Wizard of Oz");
movies.add("Jurassic Park");
movies.add("The Lion King");
movies.add("The Princess Bride");
movies.add("The Chronicles of Narnia");

// Display all movies using a for-each loop
System.out.println("Movie Collection:");

int index = 0;

for (String movie : movies) {
    System.out.println(index + ": " + movie);
    index++;
}

// Ask the user to select a movie
Scanner input = new Scanner(System.in);

System.out.print("\nEnter the number of the movie you want to see again: ");

String userInput = input.nextLine();

try {
    // Convert String input to an Integer using autoboxing
    Integer selection = Integer.parseInt(userInput);

    // Use auto-unboxing to retrieve the selected movie
    System.out.println("Selected movie: " + movies.get(selection));

} catch (IndexOutOfBoundsException | NumberFormatException e) {
    System.out.println("Exception thrown: Out of Bounds");
}

input.close();

    }
}