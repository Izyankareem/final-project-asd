import java.util.LinkedList;
import java.util.Queue;

public class Graph {
    static int[][] matrix;

    public static void init(int size) {
        matrix = new int[size][size];
    }

    public static int indexOf(String name) {
        for (int i = 0; i < Menu.menuList.size(); i++) {
            if (Menu.menuList.get(i).name.equals(name))
                return i;
        }
        return -1;
    }

    public static void addEdge(String a, String b, int weight) {
        int i = indexOf(a);
        int j = indexOf(b);
        matrix[i][j] += weight;
        matrix[j][i] += weight;
    }

    public static void bfsRecommendation(int start, int maxDepth) {
        int n = matrix.length;
        boolean[] visited = new boolean[n];
        int[] level = new int[n];
        Queue<Integer> queue = new LinkedList<>();

        queue.add(start);
        visited[start] = true;

        System.out.println("\n====== RECOMMENDATIONS ======");
        System.out.println("Because you bought " + Menu.menuList.get(start).name + ":");

        boolean found = false;
        while (!queue.isEmpty()) {
            int current = queue.poll();

            int weight = matrix[start][current];
            if (level[current] > 0 && weight > 1) {
                Menu menu = Menu.menuList.get(current);
                System.out.println("[Level " + level[current] + "] " + menu.name + " " + weight + "x sold together");
                found = true;
            }

            if (level[current] == maxDepth)
                continue;

            for (int j = 0; j < n; j++) {
                // Check if there is any connection between selected menu and next menu
                if (matrix[current][j] > 0 && !visited[j]) {
                    visited[j] = true;
                    level[j] = level[current] + 1;
                    queue.add(j);
                }
            }
        }

        if (!found)
            System.out.println("No recommendation yet.");
        System.out.println();
    }

    public static void printGraph() {
        int n = matrix.length;
        System.out.println("\n====== FREQUENTLY BOUGHT TOGETHER ======");
        for (int i = 0; i < n; i++) {
            System.out.println(Menu.menuList.get(i).name + " is often bought with:");

            boolean hasEdge = false;
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] > 0) {
                    System.out.println("-> " + Menu.menuList.get(j).name + " (" + matrix[i][j] + "x)");
                    hasEdge = true;
                }
            }

            if (!hasEdge) {
                System.out.println("(never bought with other menu yet)");
            }
            System.out.println();
        }
    }
}
