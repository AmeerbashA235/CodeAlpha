import java.util.*;

public class GraphConnectivity {

    static ArrayList<Integer>[] graph;
    static boolean[] visited;
    static boolean cycle = false;

    static void dfs(int v, int parent) {
        visited[v] = true;

        for (int next : graph[v]) {
            if (!visited[next]) {
                dfs(next, v);
            } else if (next != parent) {
                cycle = true;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int v = sc.nextInt();

        System.out.print("Enter number of edges: ");
        int e = sc.nextInt();

        graph = new ArrayList[v];
        visited = new boolean[v];

        for (int i = 0; i < v; i++)
            graph[i] = new ArrayList<>();

        System.out.println("Enter edges:");
        for (int i = 0; i < e; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();

            graph[a].add(b);
            graph[b].add(a);
        }

        dfs(0, -1);

        boolean connected = true;

        for (boolean x : visited) {
            if (!x) {
                connected = false;
                break;
            }
        }

        System.out.println("Graph Connected: " + connected);
        System.out.println("Cycle Present: " + cycle);

        sc.close();
    }
}