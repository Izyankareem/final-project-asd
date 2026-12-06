
import java.util.Scanner;

public class Test {
    static Scanner scUserInput = new Scanner(System.in);

    public static void main(String[] args) {
        Scanner sc = new Scanner(Test.class.getResourceAsStream("menu.txt"));

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            String[] data = line.split(";");

            Menu.addMenu(
                    data[0],
                    data[1],
                    Integer.parseInt(data[2]),
                    Integer.parseInt(data[3]));
        }
        sc.close();

        System.out.println("================================");
        System.out.println("     WARONG PITOETOER SYSTEM");
        System.out.println("================================");

        while (true) {
            showMainMenu();
            String userInput = scUserInput.next();

            if (userInput.equalsIgnoreCase("exit") || userInput.equals("3")) {
                System.out.println("\nThank you for using our service!");
                break;
            }

            switch (userInput) {
                case "1":
                    filterByCategory();
                    break;

                case "2":
                    Search.filterCategory("All");
                    break;

                default:
                    System.out.println("\n[!] Invalid input! Please try again.");
            }
        }

        scUserInput.close();
    }

    public static void showMainMenu() {
        System.out.println("\n--------------------------------");
        System.out.println("Please select our services:");
        System.out.println("--------------------------------");
        System.out.println("[1] Filter menu by category");
        System.out.println("[2] View all menu");
        System.out.println("[3] Exit");
        System.out.println("--------------------------------");
        System.out.print("Select service: ");
    }

    public static void filterByCategory() {
        System.out.println("\n--------------------------------");
        System.out.println("       FILTER BY CATEGORY");
        System.out.println("--------------------------------");
        System.out.println("[1] Food");
        System.out.println("[2] Drink");
        System.out.println("[0] Back to main menu");
        System.out.println("--------------------------------");
        System.out.print("Select category: ");
        while (true) {

            String userInput = scUserInput.next();

            switch (userInput) {
                case "1":
                    Search.filterCategory("Food");
                    break;

                case "2":
                    Search.filterCategory("Drink");
                    break;

                case "0":
                    return;

                default:
                    System.out.println(
                            "\n[!] Invalid category! Please try again.");
            }
        }
    }
}
