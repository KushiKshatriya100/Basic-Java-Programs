import java.util.*;

public class FruitBowl1 {
    static class Point {
        int x, y;
        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    static long cross(Point O, Point A, Point B) {
        return (long)(A.x - O.x) * (B.y - O.y) - (long)(A.y - O.y) * (B.x - O.x);
    }

   
    static double dist(Point a, Point b) {
        return Math.sqrt((a.x - b.x) * (a.x - b.x) + (a.y - b.y) * (a.y - b.y));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of points: ");
        int n = sc.nextInt();

        Point[] pts = new Point[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter x y: ");
            int x = sc.nextInt();
            int y = sc.nextInt();
            pts[i] = new Point(x, y);
        }

 
        Arrays.sort(pts, (a, b) -> a.x == b.x ? a.y - b.y : a.x - b.x);

        List<Point> lower = new ArrayList<>();
        for (Point p : pts) {
            while (lower.size() >= 2 && cross(lower.get(lower.size()-2), lower.get(lower.size()-1), p) <= 0) {
                lower.remove(lower.size()-1);
            }
            lower.add(p);
        }

        double perimeter = 0.0;
        for (int i = 1; i < lower.size(); i++) {
            perimeter += dist(lower.get(i), lower.get(i-1));
        }

        System.out.printf("The Perimeter of the bowl is : %.2f (rounded: %d)\n", perimeter, Math.round(perimeter));
    }
}
