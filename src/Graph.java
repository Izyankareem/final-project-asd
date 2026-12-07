import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Queue;

public class Graph {
    static LinkedHashMap<String, ArrayList<Edge>> adjList = new LinkedHashMap<>();

    public static void increaseWeight(String a, String b, int amount) {
        Edge ab = findEdge(a, b);
        if (ab == null) {
            addEdge(a, b, amount);
            return;
        }

        int newWeight = ab.weight + amount;
        adjList.get(a).remove(ab);
        adjList.get(b).remove(findEdge(b, a));
        addEdge(a, b, newWeight);
    }

    private static Edge findEdge(String from, String to) {
        if (!adjList.containsKey(from))
            return null;
        for (Edge e : adjList.get(from)) {
            if (e.to.equals(to))
                return e;
        }
        return null;
    }

    public static void addEdge(String from, String to, int weight) {
        insertSorted(from, new Edge(to, weight));
        insertSorted(to, new Edge(from, weight));
    }

    private static void insertSorted(String node, Edge edge) {
        adjList.putIfAbsent(node, new ArrayList<>());
        ArrayList<Edge> neighbors = adjList.get(node);

        int i = 0;
        while (i < neighbors.size() && neighbors.get(i).weight >= edge.weight)
            i++;
        neighbors.add(i, edge);
    }

    public static void bfsRecommendation(String start, int maxDepth) {
        if (!adjList.containsKey(start)) {
            System.out.println("No recommendation for " + start + ".");
            return;
        }

        Queue<String> queue = new LinkedList<>();
        HashMap<String, Integer> level = new HashMap<>();
        HashSet<String> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);
        level.put(start, 0);

        System.out.println("\n====== RECOMMENDATIONS ======");
        System.out.println("Because you bought " + start + ":");

        int printedLevel = 0;
        while (!queue.isEmpty()) {
            String current = queue.poll();
            int currentLevel = level.get(current);

            if (currentLevel > 0) {
                if (currentLevel != printedLevel) {
                    printedLevel = currentLevel;
                    System.out.println(currentLevel == 1
                            ? "\n[Often bought together]"
                            : "\n[You might also like - level " + currentLevel + "]");
                }
                System.out.println("- " + current);
            }

            if (currentLevel == maxDepth)
                continue;

            for (Edge e : adjList.get(current)) {
                if (!visited.contains(e.to)) {
                    visited.add(e.to);
                    level.put(e.to, currentLevel + 1);
                    queue.add(e.to);
                }
            }
        }
        System.out.println();
    }

    public static void printGraph() {
        System.out.println("\n====== RECOMMENDATION GRAPH ======");
        for (String node : adjList.keySet()) {
            System.out.print(node + " -> ");
            ArrayList<Edge> neighbors = adjList.get(node);
            for (int i = 0; i < neighbors.size(); i++) {
                Edge e = neighbors.get(i);
                System.out.print(e.to + "(" + e.weight + ")");
                if (i < neighbors.size() - 1)
                    System.out.print(", ");
            }
            System.out.println();
        }
    }
}
