import java.io.*;
import java.util.*;

public class BusCount {
    static class Edge {
        int to, w;

        Edge(int t, int w) {
            to = t;
            w = w;
        }
    }

    static class Result {
        int leftover, buses;

        Result(int l, int b) {
            leftover = l;
            buses = b;
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int M = Integer.parseInt(br.readLine().trim());

        int[][] matrix = new int[M][M];
        for (int i = 0; i < M; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int j = 0; j < M; j++) {
                matrix[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        int[] employees = new int[M];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 1; i < M; i++) {
            employees[i] = Integer.parseInt(st.nextToken());
        }

        int capacity = Integer.parseInt(br.readLine().trim());

        // Build graph
        List<List<Edge>> graph = new ArrayList<>();
        for (int i = 0; i < M; i++)
            graph.add(new ArrayList<>());
        for (int i = 0; i < M; i++) {
            for (int j = i + 1; j < M; j++) {
                int w = matrix[i][j];
                graph.get(i).add(new Edge(j, w));
                graph.get(j).add(new Edge(i, w));
            }
        }

        // Dijkstra from office (0)
        int[] dist = new int[M];
        int[] parent = new int[M];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        dist[0] = 0;

        boolean[] vis = new boolean[M];
        for (int i = 0; i < M; i++) {
            int u = -1, best = Integer.MAX_VALUE;
            for (int j = 0; j < M; j++) {
                if (!vis[j] && dist[j] < best) {
                    best = dist[j];
                    u = j;
                }
            }
            vis[u] = true;
            for (Edge e : graph.get(u)) {
                if (dist[u] + e.w < dist[e.to]) {
                    dist[e.to] = dist[u] + e.w;
                    parent[e.to] = u;
                }
            }
        }

        // Build tree
        List<List<Integer>> tree = new ArrayList<>();
        for (int i = 0; i < M; i++)
            tree.add(new ArrayList<>());
        for (int i = 1; i < M; i++) {
            if (parent[i] != -1) {
                tree.get(parent[i]).add(i);
            }
        }

        // DFS bus calculation
        Result res = dfs(0, tree, employees, capacity);
        System.out.println(res.buses);
    }

    static Result dfs(int node, List<List<Integer>> tree, int[] employees, int cap) {
        int total = employees[node];
        int buses = 0;

        for (int child : tree.get(node)) {
            Result r = dfs(child, tree, employees, cap);
            buses += r.buses;
            total += r.leftover;
        }

        buses += total / cap;
        int leftover = total % cap;

        if (node == 0) {
            if (leftover > 0)
                buses++;
            leftover = 0;
        }

        return new Result(leftover, buses);
    }
}
