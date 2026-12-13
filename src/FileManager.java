import java.io.File;
import java.io.PrintWriter;

public class FileManager {
    public static void saveMenu() {
        try {
            PrintWriter pw = new PrintWriter(new File("src/menu.txt"));
            for (Menu m : Menu.menuList) {
                pw.println(m.name + ";" + m.category + ";" + m.price + ";" + m.sold);
            }
            pw.close();
        } catch (Exception e) {
            System.out.println("[!] Failed to save menu.txt");
        }
    }

    public static void saveRecommendation() {
        try {
            PrintWriter pw = new PrintWriter(new File("src/recommendation.txt"));
            int n = Graph.matrix.length;
            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    if (Graph.matrix[i][j] > 0) {
                        pw.println(Menu.menuList.get(i).name + ";" + Menu.menuList.get(j).name + ";" + Graph.matrix[i][j]);
                    }
                }
            }
            pw.close();
        } catch (Exception e) {
            System.out.println("[!] Failed to save recommendation.txt");
        }
    }
}
