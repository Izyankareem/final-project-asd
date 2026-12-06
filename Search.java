public class Search {
    public static void filterCategory(String category) {
        boolean found = false;

        for (int i = 0; i < Menu.menuList.size(); i++) {
            if (Menu.menuList.get(i).category.equalsIgnoreCase(category)) {
                Menu.menuList.get(i).print();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Tidak ada menu dengan kategori " + category);
        }
    }
}
