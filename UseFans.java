import java.util.ArrayList;

public class UseFans {
public static void displayFan(Fan fan) {
    System.out.println("Speed: " + fan.getSpeed());
    System.out.println("On: " + fan.isOn());
    System.out.println("Radius: " + fan.getRadius());
    System.out.println("Color: " + fan.getColor());
}
public static void displayFans(ArrayList<Fan> fans) {
    for (Fan fan : fans) {
        displayFan(fan);
        System.out.println();
    }
}
public static void main(String[] args) {

    // Create a collection of Fan objects
    ArrayList<Fan> fans = new ArrayList<>();

    // Create and add Fan objects to the collection
    fans.add(new Fan());
    fans.add(new Fan(Fan.SLOW, true, 8, "blue"));
    fans.add(new Fan(Fan.MEDIUM, false, 10, "red"));
    fans.add(new Fan(Fan.FAST, true, 12, "black"));

    // Display the collection of fans
    System.out.println("Displaying All Fans:");
    displayFans(fans);

    // Display one individual fan
    System.out.println("Displaying One Fan:");
    displayFan(fans.get(1));
}
}
