import java.util.ArrayList;

public class Menu {
    static ArrayList<Menu> menuList = new ArrayList<>();

    String name;
    String category;
    int price;
    int sold;

    public Menu(String name, String category, int price, int sold) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.sold = sold;
    }

    public static void addMenu(String name, String category, int price, int sold) {
        menuList.add(new Menu(name, category, price, sold));
    }

    public void print() {
        System.out.println(name + " " + sold + "x");
    }

    public void printDetail() {
        System.out.println("====== ITEM DETAILS ======");
        System.out.println("Name\t\t: " + name);
        System.out.println("Category\t: " + category);
        System.out.println("Price\t\t: " + price);
        System.out.println("Sold\t\t: " + sold);
        System.out.println();
    }
}
