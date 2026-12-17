import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Scanner;

public class Main {
    static Scanner scUserInput = new Scanner(System.in);
    static int orderCount = 0;

    public static void main(String[] args) {
        loadData();

        System.out.println("================================");
        System.out.println("     WARONG PITOETOER SYSTEM");
        System.out.println("================================");
        do {
            showMainMenu();
            String userInput = scUserInput.next();

            if (userInput.equalsIgnoreCase("0")) {
                System.out.println("\nThank you for using our service!");
                break;
            }

            switch (userInput) {
                case "1":
                    filterByCategory();
                    break;

                case "2":
                    sortMenu();
                    break;

                case "3":
                    buyMenu();
                    break;

                case "4":
                    Graph.printGraph();
                    break;

                case "5":
                    showSearchMenu();
                    break;

                default:
                    System.out.println("\n[!] Invalid input! Please try again.");
            }
        } while (true);
    }

    public static void loadData() {
        Scanner scMenu = new Scanner(Main.class.getResourceAsStream("menu.txt"));
        while (scMenu.hasNextLine()) {
            String[] data = scMenu.nextLine().split(";");
            Menu.addMenu(data[0], data[1], Integer.parseInt(data[2]), Integer.parseInt(data[3]));
        }
        scMenu.close();

        Graph.init(Menu.menuList.size());

        Scanner scRec = new Scanner(Main.class.getResourceAsStream("recommendation.txt"));
        while (scRec.hasNextLine()) {
            String[] data = scRec.nextLine().split(";");
            Graph.addEdge(data[0], data[1], Integer.parseInt(data[2]));
        }
        scRec.close();
    }

    // Linear search
    public static void filterByCategory() {
        System.out.println("\n--------------------------------");
        System.out.println("       FILTER BY CATEGORY");
        System.out.println("--------------------------------");
        System.out.println("[1] Food");
        System.out.println("[2] Drink");
        System.out.println("[0] Back to main menu");
        System.out.println("--------------------------------");
        System.out.print("Select category: ");
        int userInput = checkIsNumber(scUserInput.next());

        switch (userInput) {
            case 1:
                Search.filterCategory("Food");
                break;

            case 2:
                Search.filterCategory("Drink");
                break;

            case 0:
                return;

            default:
                System.out.println(
                        "\n[!] Invalid category! Please try again.");
        }
    }

    public static void buyMenu() {
        // ordered by insertion
        LinkedHashMap<Menu, Integer> cart = new LinkedHashMap<>();

        while (true) {
            System.out.println("\n--------------------------------");
            System.out.println("            BUY MENU");
            System.out.println("--------------------------------");
            for (int i = 0; i < Menu.menuList.size(); i++) {
                Menu m = Menu.menuList.get(i);
                System.out.println("[" + (i + 1) + "] " + m.name + " - Rp" + m.price);
            }
            System.out.println("[0] " + (cart.isEmpty() ? "Back to main menu" : "Finish & checkout"));
            if (!cart.isEmpty())
                System.out.println("[C] Cancel order");
            System.out.println("--------------------------------");
            System.out.print("Select menu to buy: ");
            String input = scUserInput.next();

            if (!cart.isEmpty() && input.equalsIgnoreCase("c")) {
                if (confirmCancel())
                    return;
                continue;
            }

            int choice = checkIsNumber(input);

            if (choice == 0)
                break;
            if (choice < 1 || choice > Menu.menuList.size()) {
                System.out.println("\n[!] Invalid menu! Please try again.");
                continue;
            }

            System.out.print("Quantity: ");
            int qty = checkIsNumber(scUserInput.next());
            if (qty < 1) {
                System.out.println("\n[!] Quantity must be a number of at least 1.");
                continue;
            }

            Menu item = Menu.menuList.get(choice - 1);
            cart.merge(item, qty, Integer::sum);
            System.out.println("\n" + qty + "x " + item.name + " added to cart.");

            Graph.bfsRecommendation(choice - 1, 2);

            String answer;
            while (true) {
                System.out.print("Add another item? (y = yes, n = checkout, c = cancel order): ");
                answer = scUserInput.next();

                if (answer.equalsIgnoreCase("y") || answer.equalsIgnoreCase("n"))
                    break;

                if (answer.equalsIgnoreCase("c")) {
                    if (confirmCancel())
                        return;
                    continue;
                }

                System.out.println("\n[!] Invalid input! Please type y, n, or c.");
            }

            if (answer.equalsIgnoreCase("n"))
                break;
        }

        if (cart.isEmpty())
            return;

        checkout(cart);
    }

    public static void checkout(LinkedHashMap<Menu, Integer> cart) {
        orderCount++;
        int totalQty = 0;
        int totalPrice = 0;

        System.out.println("\n========== ORDER SUMMARY ==========");
        System.out.println("Order #" + orderCount);
        System.out.println("-----------------------------------");
        for (Menu m : cart.keySet()) {
            int qty = cart.get(m);
            int subtotal = m.price * qty;
            totalQty += qty;
            totalPrice += subtotal;
            System.out.printf("%-14s %2dx Rp%-6d = Rp%d%n", m.name, qty, m.price, subtotal);

            m.sold += qty;
        }
        System.out.println("-----------------------------------");
        System.out.println("Total items : " + totalQty);
        System.out.println("Total price : Rp" + totalPrice);
        System.out.println("===================================");

        ArrayList<Menu> cartItems = new ArrayList<>(cart.keySet());
        for (int i = 0; i < cartItems.size(); i++) {
            for (int j = i + 1; j < cartItems.size(); j++) {
                Graph.addEdge(cartItems.get(i).name, cartItems.get(j).name, 1);
            }
        }

        FileManager.saveMenu();
        FileManager.saveRecommendation();
        System.out.println("Thank you! Sales data has been saved.");
    }

    public static void sortMenu() {
        System.out.println("\n--------------------------------");
        System.out.println("        SORT MENU BY SOLD");
        System.out.println("--------------------------------");
        System.out.println("[1] Best seller first (descending)");
        System.out.println("[2] Least sold first (ascending)");
        System.out.println("[0] Back to main menu");
        System.out.println("--------------------------------");
        System.out.print("Select order: ");
        int userInput = checkIsNumber(scUserInput.next());

        switch (userInput) {
            case 1:
                sortBySold("desc");
                break;

            case 2:
                sortBySold("asc");
                break;

            case 0:
                return;

            default:
                System.out.println("\n[!] Invalid option! Please try again.");
        }
    }

    public static void sortBySold(String direction) {
        Menu[] arr = Menu.menuList.toArray(new Menu[0]);

        boolean ascending = direction.equalsIgnoreCase("asc");
        Sort.mergeSortBySold(arr, ascending);

        System.out.println("\n====== MENU BY SOLD (" + (ascending ? "ASC" : "DESC") + ") ======");
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("%d. %-14s %3dx%n", i + 1, arr[i].name, arr[i].sold);
        }
    }

    public static void showSearchMenu() {
        System.out.println("\n--------------------------------");
        System.out.println("        SEARCH MENU BY NAME");
        System.out.println("--------------------------------");
        System.out.print("Enter menu name: ");
        scUserInput.nextLine();
        String keyword = scUserInput.nextLine();
        Search.searchByName(keyword);
    }

    public static void showMainMenu() {
        System.out.println("\n--------------------------------");
        System.out.println("Please select our services:");
        System.out.println("--------------------------------");
        System.out.println("[1] Filter menu by category");
        System.out.println("[2] Sort menu by sold");
        System.out.println("[3] Buy menu");
        System.out.println("[4] Show frequently bought together");
        System.out.println("[5] Search menu by name");
        System.out.println("[0] Exit");
        System.out.println("--------------------------------");
        System.out.print("Select service: ");
    }

    public static int checkIsNumber(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static boolean confirmCancel() {
        System.out.print("Are you sure you want to cancel this order? (y/n): ");
        if (scUserInput.next().equalsIgnoreCase("y")) {
            System.out.println("\nOrder cancelled. Nothing was saved.");
            return true;
        }
        System.out.println("\nCancel aborted. Your cart is kept.");
        return false;
    }
}
