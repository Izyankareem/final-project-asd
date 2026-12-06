import java.util.Scanner;

public class Main {
    static Scanner scUserInput = new Scanner(System.in);

    public static void main(String[] args) {
        Scanner sc = new Scanner(Main.class.getResourceAsStream("menu.txt"));
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            String[] data = line.split(";");
            Menu.addMenu(data[0], data[1], Integer.parseInt(data[2]), Integer.parseInt(data[3]));
        }
        sc.close();

        System.out.println("Welcome to Warong Pitoetoer System!");
        do {
            System.out.println("Please select our services!");
            System.out.println("1. Filter menu by category");
            String userInput = scUserInput.next();
            if (userInput.equalsIgnoreCase("1")) {
                filterByCategory();
            } else {
                System.out.println("Not found!");
            }

            if (userInput.equalsIgnoreCase("exit"))
                break;
        } while (true);
    }

    public static void filterByCategory() {
        System.out.println("Select category (input number): \n1. Food \n2. Drink");
        int userInput = scUserInput.nextInt();

        if (userInput == 1) {
            Search.filterCategory("Food");
        } else if (userInput == 2) {
            Search.filterCategory("Drink");
        } else {
            System.out.println("Not found!");
        }
    }
}
