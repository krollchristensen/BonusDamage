import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Spørg brugeren hvor mange attacks der skal vises
        System.out.print("Indtast antal attacks: ");
        int antal = scanner.nextInt();

        // For-løkke fra 1 til det antal brugeren har skrevet
        for (int n = 1; n <= antal; n++) {
            // Beregn damage som kvadrattallet
            int damage = n * n;

            // Udskriv en "gaming-style" besked
            System.out.println("⚔️ Attack " + n + " giver " + damage + " damage!");
        }
    }
}
