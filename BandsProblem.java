import java.util.*;

public class BandsProblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int S = sc.nextInt();
        char[][] grid = new char[S][S];
        for (int i = 0; i < S; i++) {
            String row = sc.next();
            for (int j = 0; j < S; j++)
                grid[i][j] = row.charAt(j);
        }

        List<int[]> crosses = new ArrayList<>();
        // detect crossing: top cell shows char ('1' or '2'), but the other band passes
        // under
        for (int i = 0; i < S; i++) {
            for (int j = 0; j < S; j++) {
                char c = grid[i][j];
                if (c != '1' && c != '2')
                    continue;
                // check two possible perpendicular patterns:
                // pattern A: current is vertical of its band, and left+right are other band
                // (horizontal)
                // pattern B: current is horizontal of its band, and up+down are other band
                // (vertical)
                if (isVerticalStraight(grid, S, i, j, c) && hasHorizontalOther(grid, S, i, j, c)) {
                    crosses.add(new int[] { i, j });
                } else if (isHorizontalStraight(grid, S, i, j, c) && hasVerticalOther(grid, S, i, j, c)) {
                    crosses.add(new int[] { i, j });
                }
            }
        }

        if (crosses.isEmpty()) {
            System.out.println(0);
            return;
        }

        // Check whether all crossing cells have the same top-band character
        char top = grid[crosses.get(0)[0]][crosses.get(0)[1]];
        boolean allSame = true;
        for (int[] p : crosses) {
            if (grid[p[0]][p[1]] != top) {
                allSame = false;
                break;
            }
        }

        if (!allSame)
            System.out.println("Impossible");
        else
            System.out.println(crosses.size());
    }

    // helper: bounds
    static boolean inBounds(int S, int i, int j) {
        return i >= 0 && j >= 0 && i < S && j < S;
    }

    // current cell (i,j) with char c: check it's a straight vertical segment of
    // band c (up and down are same char)
    static boolean isVerticalStraight(char[][] g, int S, int i, int j, char c) {
        return inBounds(S, i - 1, j) && inBounds(S, i + 1, j) && g[i - 1][j] == c && g[i + 1][j] == c;
    }

    // check current is straight horizontal (left and right same char)
    static boolean isHorizontalStraight(char[][] g, int S, int i, int j, char c) {
        return inBounds(S, i, j - 1) && inBounds(S, i, j + 1) && g[i][j - 1] == c && g[i][j + 1] == c;
    }

    // check other band (not c) has left+right neighbors (horizontal)
    static boolean hasHorizontalOther(char[][] g, int S, int i, int j, char c) {
        char o = (c == '1') ? '2' : '1';
        return inBounds(S, i, j - 1) && inBounds(S, i, j + 1) && g[i][j - 1] == o && g[i][j + 1] == o;
    }

    // check other band has up+down neighbors (vertical)
    static boolean hasVerticalOther(char[][] g, int S, int i, int j, char c) {
        char o = (c == '1') ? '2' : '1';
        return inBounds(S, i - 1, j) && inBounds(S, i + 1, j) && g[i - 1][j] == o && g[i + 1][j] == o;
    }
}
