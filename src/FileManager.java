import java.io.File;
import java.io.PrintWriter;
import java.util.HashSet;
import java.util.Scanner;

public class FileManager {
    // Baca & tulis langsung ke file di folder src (program dijalankan dari root project).
    // Jangan pakai getResource: itu menunjuk ke salinan di folder build VS Code.
    private static final String FOLDER = "src/";

    private static Scanner openRead(String fileName) throws Exception {
        return new Scanner(new File(FOLDER + fileName));
    }

    private static PrintWriter openWrite(String fileName) throws Exception {
        return new PrintWriter(new File(FOLDER + fileName));
    }

    public static void loadMenu() throws Exception {
        Scanner sc = openRead("menu.txt");
        while (sc.hasNextLine()) {
            String[] data = sc.nextLine().split(";");
            Menu.addMenu(data[0], data[1], Integer.parseInt(data[2]), Integer.parseInt(data[3]));
        }
        sc.close();
    }

    public static void saveMenu() throws Exception {
        PrintWriter pw = openWrite("menu.txt");
        for (Menu m : Menu.menuList) {
            pw.println(m.name + ";" + m.category + ";" + m.price + ";" + m.sold);
        }
        pw.close();
    }

    public static void loadRecommendation() throws Exception {
        Scanner sc = openRead("rekomendasi.txt");
        while (sc.hasNextLine()) {
            String[] data = sc.nextLine().split(";");
            Graph.addEdge(data[0], data[1], Integer.parseInt(data[2]));
        }
        sc.close();
    }

    public static void saveRecommendation() throws Exception {
        HashSet<String> written = new HashSet<>();
        PrintWriter pw = openWrite("rekomendasi.txt");
        for (String node : Graph.adjList.keySet()) {
            for (Edge e : Graph.adjList.get(node)) {
                if (written.contains(e.to + ";" + node))
                    continue;
                written.add(node + ";" + e.to);
                pw.println(node + ";" + e.to + ";" + e.weight);
            }
        }
        pw.close();
    }
}
