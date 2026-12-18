
import java.util.Random;
import java.util.Scanner;

public class FriendshipMessageGenerator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String[] messages = {
            "A true friend is always special!",
            "Friendship makes life beautiful!",
            "Good friends create good memories!",
            "A friend is a gift of happiness!",
            "Thanks for being an amazing friend!",
            "Friends make every moment memorable!"
        };

        System.out.println("===== FRIENDSHIP MESSAGE GENERATOR =====");

        System.out.print("Enter your friend's name: ");
        String name = sc.nextLine();

        int index = random.nextInt(messages.length);

        System.out.println("\nHello, " + name + "!");
        System.out.println("Your Friendship Message:");
        System.out.println(messages[index]);

        sc.close();
    }
}
