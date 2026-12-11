# import java.util.*;

public class Lab8 {

    // ---------- Part 1.2: Adjacency list (U-Z graph) ----------
    public static Map<String, List<String>> buildGraphUVWXYZ() {
        Map<String, List<String>> graph = new HashMap<>();
        for (String node : new String[]{"U", "V", "W", "X", "Y", "Z"}) {
            graph.put(node, new ArrayList<>());
        }
        // a: U-V
        graph.get("U").add("V"); graph.get("V").add("U");
        // b: V-Z
        graph.get("V").add("Z"); graph.get("Z").add("V");
        // c: V-V is a self-loop; left out per the lab's "no self-loops" rule
        // d: W-Z
        graph.get("W").add("Z"); graph.get("Z").add("W");
        // e: X-Z
        graph.get("X").add("Z"); graph.get("Z").add("X");
        // f: W-X
        graph.get("W").add("X"); graph.get("X").add("W");
        // g: U-W
        graph.get("U").add("W"); graph.get("W").add("U");
        // h: W-Y
        graph.get("W").add("Y"); graph.get("Y").add("W");
        // j: U-Y
        graph.get("U").add("Y"); graph.get("Y").add("U");
        return graph;
    }

    public static void printAdjList(Map<String, List<String>> graph) {
        for (String node : new TreeMap<>(graph).keySet()) {
            System.out.println(node + " -> " + graph.get(node));
        }
    }

    // ---------- Part 1.3: Adjacency matrix ----------
    public static int[][] buildMatrix() {
        // Nodes: U=0, V=1, W=2, X=3, Y=4, Z=5
        int n = 6;
        int[][] matrix = new int[n][n];
        matrix[0][1] = 1; matrix[1][0] = 1; // a: U-V
        matrix[1][5] = 1; matrix[5][1] = 1; // b: V-Z
        matrix[2][5] = 1; matrix[5][2] = 1; // d: W-Z
        matrix[3][5] = 1; matrix[5][3] = 1; // e: X-Z
        matrix[2][3] = 1; matrix[3][2] = 1; // f: W-X
        matrix[0][2] = 1; matrix[2][0] = 1; // g: U-W
        matrix[2][4] = 1; matrix[4][2] = 1; // h: W-Y
        matrix[0][4] = 1; matrix[4][0] = 1; // j: U-Y
        return matrix;
    }

    public static void printMatrix(int[][] matrix) {
        String[] labels = {"U", "V", "W", "X", "Y", "Z"};
        System.out.print("  ");
        for (String l : labels) System.out.print(l + " ");
        System.out.println();
        for (int i = 0; i < matrix.length; i++) {
            System.out.print(labels[i] + " ");
            for (int val : matrix[i]) System.out.print(val + " ");
            System.out.println();
        }
    }

    // ---------- Part 1.5: buildGraph with integer nodes ----------
    public static Map<Integer, List<Integer>> buildGraph(int[][] edges) {
        // 1. Create the map
        Map<Integer, List<Integer>> graph = new HashMap<>();
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1];
            // 2. Make sure both endpoints exist, then add both directions
            graph.putIfAbsent(u, new ArrayList<>());
            graph.putIfAbsent(v, new ArrayList<>());
            graph.get(u).add(v);
            graph.get(v).add(u);
        }
        // 3. Return the map
        return graph;
    }

    // ---------- Part 2.4: BFS skeleton completed ----------
    public static void bfs(Map<Integer, List<Integer>> graph, int start) {
        if (!graph.containsKey(start)) return;
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();
        visited.add(start);
        queue.add(start);
        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");
            for (int neighbor : graph.getOrDefault(current, new ArrayList<>())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
    }

    // ---------- Part 2.5: Corrected buggy BFS ----------
    public static void bfsFixed(Map<Integer, List<Integer>> graph, int start) {
        if (!graph.containsKey(start)) return;          // fixes the start-node null case
        Set<Integer> visited = new HashSet<>();          // fixes the infinite loop
        Queue<Integer> queue = new LinkedList<>();
        visited.add(start);
        queue.add(start);
        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");
            for (int neighbor : graph.getOrDefault(current, new ArrayList<>())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
    }

    // ---------- Part 2.6: BFS on an adjacency matrix ----------
    public static void bfsMatrix(int[][] matrix, int start) {
        int n = matrix.length;
        boolean[] visited = new boolean[n];
        Queue<Integer> queue = new LinkedList<>();
        visited[start] = true;
        queue.add(start);
        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");
            for (int j = 0; j < n; j++) {               // scans a full row: O(V)
                if (matrix[current][j] == 1 && !visited[j]) {
                    visited[j] = true;
                    queue.add(j);
                }
            }
        }
    }

    // ---------- Coding quiz Q1 ----------
    public static int[][] buildMatrix(int[][] edges, int n) {
        int[][] matrix = new int[n][n];
        for (int[] e : edges) {
            matrix[e[0]][e[1]] = 1;
            matrix[e[1]][e[0]] = 1;
        }
        return matrix;
    }

    public static int degree(int[][] matrix, int node) {
        int count = 0;
        for (int j = 0; j < matrix.length; j++) {
            count += matrix[node][j];
        }
        return count;
    }

    // ---------- Coding quiz Q2 ----------
    public static Map<Integer, List<Integer>> matrixToList(int[][] matrix) {
        Map<Integer, List<Integer>> graph = new TreeMap<>();
        for (int i = 0; i < matrix.length; i++) {
            graph.put(i, new ArrayList<>());             // every node appears, even with no neighbors
            for (int j = 0; j < matrix.length; j++) {    // j goes up, so lists come out sorted
                if (matrix[i][j] == 1) graph.get(i).add(j);
            }
        }
        return graph;
    }

    public static void main(String[] args) {
        System.out.println("== Adjacency list (U-Z) ==");
        printAdjList(buildGraphUVWXYZ());

        System.out.println("\n== Adjacency matrix (U-Z) ==");
        printMatrix(buildMatrix());

        int[][] edges = {{0, 1}, {0, 2}, {1, 3}, {2, 3}, {4, 5}};
        Map<Integer, List<Integer>> g = buildGraph(edges);
        System.out.println("\n== Section 1.5 graph ==");
        System.out.println(new TreeMap<>(g));

        System.out.print("\nBFS from 0: ");
        bfs(g, 0);
        System.out.println();

        Map<Integer, List<Integer>> small = buildGraph(new int[][]{{1, 2}, {2, 3}, {2, 4}});
        System.out.print("BFS from 1 (1-2-3, 4 on 2): ");
        bfs(small, 1);
        System.out.println();
        System.out.print("BFS from 3: ");
        bfs(small, 3);
        System.out.println();

        int[][] qEdges = {{0, 1}, {0, 2}, {1, 2}, {2, 3}};
        int[][] m = buildMatrix(qEdges, 4);
        System.out.println("\nQuiz: degree(2) = " + degree(m, 2));
        System.out.println("Quiz: matrixToList = " + matrixToList(m));
        System.out.print("BFS on matrix from 0: ");
        bfsMatrix(m, 0);
        System.out.println();
    }
}
