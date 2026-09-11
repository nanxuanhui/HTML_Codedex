import java.util.Scanner;

public class HelloWorld {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        String restart = "y";

        while (restart.equalsIgnoreCase("y")) {

            System.out.println("==================================");
            System.out.println("      Choose Your Own Adventure");
            System.out.println("==================================\n");

            System.out.println("You wake up in the year 3433 on an unknown planet.");
            System.out.println("In front of you is a strange glowing forest.");
            System.out.println();
            System.out.println("[a] Enter the forest");
            System.out.println("[b] Walk toward a mysterious spaceship");

            System.out.print("\nYour choice: ");
            String choice1 = input.nextLine();

            if (choice1.equalsIgnoreCase("a")) {

                System.out.println("\nInside the forest you find a glowing fruit.");
                System.out.println("[a] Eat the fruit");
                System.out.println("[b] Ignore it and keep walking");

                System.out.print("\nYour choice: ");
                String choice2 = input.nextLine();

                if (choice2.equalsIgnoreCase("a")) {

                    // Ending 1
                    System.out.println();
                    System.out.println("The fruit heals your body and gives you incredible powers.");
                    System.out.println("🎉 You survive and become the guardian of the planet!");

                } else {

                    // Ending 2
                    System.out.println();
                    System.out.println("You wander too far into the forest.");
                    System.out.println("A giant alien creature appears...");
                    System.out.println("💀 You have become its dinner.");
                }

            } else {

                System.out.println("\nThe spaceship door opens.");
                System.out.println("[a] Enter the spaceship");
                System.out.println("[b] Run away");

                System.out.print("\nYour choice: ");
                String choice2 = input.nextLine();

                if (choice2.equalsIgnoreCase("a")) {

                    // Ending 3
                    System.out.println();
                    System.out.println("The ship's AI welcomes you aboard.");
                    System.out.println("🚀 You begin an adventure across the galaxy!");

                } else {

                    // Ending 2 reused
                    System.out.println();
                    System.out.println("You run away, trip over a rock,");
                    System.out.println("and fall into a deep crater.");
                    System.out.println("💀 Game Over.");
                }
            }

            System.out.print("\nPress [y] to play again: ");
            restart = input.nextLine();
            System.out.println();
        }

        System.out.println("Thanks for playing!");
        input.close();
    }
}