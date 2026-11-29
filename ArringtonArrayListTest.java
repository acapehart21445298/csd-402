import java.util.ArrayList;
import java.util.Scanner;

public class ArringtonArrayListTest {

    public static void main(String[] args) {

    Scanner input = new Scanner(System.in);
    ArrayList<Integer> numbers = new ArrayList<>();

    System.out.println("Enter integers (enter 0 to stop):");

    int number;

    do {
        System.out.print("Enter a number: ");
        number = input.nextInt();
        numbers.add(number);

    } while (number != 0);

    System.out.println("Largest number: " + max(numbers));

    ArrayList<Integer> emptyNumbers = new ArrayList<>();

    System.out.println("Largest number in empty list: " + max(emptyNumbers));

    input.close();
}

public static Integer max(ArrayList list) {

    if (list.isEmpty()) {
        return 0;
    }

    int largest = (int) list.get(0);

    for (int i = 1; i < list.size(); i++) {
        if ((int) list.get(i) > largest) {
            largest = (int) list.get(i);
        }
    }

    return largest;
}

}