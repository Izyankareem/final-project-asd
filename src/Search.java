public class Search {
    // Linear Search
    public static void filterCategory(String category) {
        boolean found = false;
        int no = 1;

        System.out.println("\n========== MENU " + category.toUpperCase() + " ==========");
        for (int i = 0; i < Menu.menuList.size(); i++) {
            Menu m = Menu.menuList.get(i);
            if (m.category.equalsIgnoreCase(category)) {
                System.out.println(no + ". " + m.name + " - Rp" + m.price + " (" + m.sold + "x sold)");
                no++;
                found = true;
            }
        }

        if (!found) {
            System.out.println("No such category found!");
        }
    }

    // Binary Search
    public static void searchByName(String keyword) {
        String key = keyword.trim().toLowerCase();

        System.out.println("\n====== SEARCH RESULT: \"" + keyword.trim() + "\" ======");
        if (key.isEmpty()) {
            System.out.println("Keyword cannot be empty!");
            return;
        }

        Menu[] arr = Menu.menuList.toArray(new Menu[0]);
        Sort.mergeSortByName(arr);

        int low = 0, high = arr.length;
        while (low < high) {
            int mid = (low + high) / 2;
            if (arr[mid].name.toLowerCase().compareTo(key) < 0)
                low = mid + 1;
            else
                high = mid;
        }

        int no = 1;
        for (int i = low; i < arr.length && arr[i].name.toLowerCase().startsWith(key); i++) {
            Menu m = arr[i];
            System.out.println(no + ". " + m.name + " [" + m.category + "] - Rp" + m.price + " (" + m.sold + "x sold)");
            no++;
        }

        if (no == 1) {
            System.out.println("No menu found with that name!");
        }
    }
}
