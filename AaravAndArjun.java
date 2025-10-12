import java.util.*;
import java.text.DecimalFormat;

public class AaravAndArjun {

    static class Point {
        int x, y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    static class Edge {
        Point p1, p2;

        Edge(Point p1, Point p2) {
            this.p1 = p1;
            this.p2 = p2;
        }

        double length() {
            return Math.sqrt(Math.pow(p1.x - p2.x, 2) + Math.pow(p1.y - p2.y, 2));
        }
    }

    // Shoelace formula for area of polygon
    static double polygonArea(List<Point> polygon) {
        int n = polygon.size();
        double area = 0;
        for (int i = 0; i < n; i++) {
            Point p1 = polygon.get(i);
            Point p2 = polygon.get((i + 1) % n);
            area += (p1.x * p2.y - p2.x * p1.y);
        }
        return Math.abs(area) / 2.0;
    }

    // Check if closed figure exists (cycle detection)
    static List<Point> findPolygon(List<Edge> edges) {
        // Build adjacency map
        Map<String, List<String>> graph = new HashMap<>();
        for (Edge e : edges) {
            String a = e.p1.x + "," + e.p1.y;
            String b = e.p2.x + "," + e.p2.y;
            graph.putIfAbsent(a, new ArrayList<>());
            graph.putIfAbsent(b, new ArrayList<>());
            graph.get(a).add(b);
            graph.get(b).add(a);
        }

        // For closed polygon each vertex should have degree 2
        for (String v : graph.keySet()) {
            if (graph.get(v).size() != 2) {
                return null; // not a polygon
            }
        }

        // Traverse cycle
        Set<String> visited = new HashSet<>();
        List<Point> polygon = new ArrayList<>();
        String start = graph.keySet().iterator().next();
        String curr = start;
        String prev = "";

        while (true) {
            visited.add(curr);
            String[] parts = curr.split(",");
            polygon.add(new Point(Integer.parseInt(parts[0]), Integer.parseInt(parts[1])));

            // find next node
            for (String nei : graph.get(curr)) {
                if (!nei.equals(prev)) {
                    prev = curr;
                    curr = nei;
                    break;
                }
            }
            if (curr.equals(start))
                break;
        }

        if (polygon.size() >= 3)
            return polygon;
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        List<Edge> edges = new ArrayList<>();
        double totalStickLength = 0;

        for (int i = 0; i < N; i++) {
            int x1 = sc.nextInt(), y1 = sc.nextInt();
            int x2 = sc.nextInt(), y2 = sc.nextInt();
            Point p1 = new Point(x1, y1);
            Point p2 = new Point(x2, y2);
            Edge e = new Edge(p1, p2);
            edges.add(e);
            totalStickLength += e.length();
        }

        // Step 1: check polygon
        List<Point> polygon = findPolygon(edges);
        if (polygon == null) {
            System.out.println("No");
            return;
        }

        // Step 2: polygon formed
        System.out.println("Yes");

        // area
        double area = polygonArea(polygon);

        // perimeter of closed figure
        double perimeter = 0;
        for (int i = 0; i < polygon.size(); i++) {
            Point p1 = polygon.get(i);
            Point p2 = polygon.get((i + 1) % polygon.size());
            perimeter += Math.sqrt(Math.pow(p1.x - p2.x, 2) + Math.pow(p1.y - p2.y, 2));
        }

        double leftoverLength = totalStickLength - perimeter;

        if (leftoverLength >= perimeter) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }

        DecimalFormat df = new DecimalFormat("0.00");
        System.out.println(df.format(area));
    }
}
