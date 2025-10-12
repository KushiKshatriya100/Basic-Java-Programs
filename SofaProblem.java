import java.util.*;

public class SofaProblem {
    static class State {
        int x, y, orientation, steps;

        State(int x, int y, int o, int s) {
            this.x = x;
            this.y = y;
            this.orientation = o;
            this.steps = s;
        }
    }

    static int M, N;
    static char[][] grid;
    static boolean[][][] visited;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        M = sc.nextInt();
        N = sc.nextInt();
        grid = new char[M][N];

        int sx = -1, sy = -1, so = -1; // start position + orientation
        int tx = -1, ty = -1, to = -1; // target position + orientation

        // read input
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                grid[i][j] = sc.next().charAt(0);
            }
        }

        // find start (s) and target (S) positions
        outer: for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                if (grid[i][j] == 's') {
                    // check right
                    if (j + 1 < N && grid[i][j + 1] == 's') {
                        sx = i;
                        sy = j;
                        so = 0; // horizontal
                        break outer;
                    }
                    // check down
                    if (i + 1 < M && grid[i + 1][j] == 's') {
                        sx = i;
                        sy = j;
                        so = 1; // vertical
                        break outer;
                    }
                }
            }
        }

        outer: for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                if (grid[i][j] == 'S') {
                    // check right
                    if (j + 1 < N && grid[i][j + 1] == 'S') {
                        tx = i;
                        ty = j;
                        to = 0; // horizontal
                        break outer;
                    }
                    // check down
                    if (i + 1 < M && grid[i + 1][j] == 'S') {
                        tx = i;
                        ty = j;
                        to = 1; // vertical
                        break outer;
                    }
                }
            }
        }

        int ans = bfs(sx, sy, so, tx, ty, to);
        if (ans == -1)
            System.out.println("Impossible");
        else
            System.out.println(ans);
    }

    static int bfs(int sx, int sy, int so, int tx, int ty, int to) {
        visited = new boolean[M][N][2];
        Queue<State> q = new LinkedList<>();
        q.add(new State(sx, sy, so, 0));
        visited[sx][sy][so] = true;

        int[][] dirs = { { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 } }; // moves

        while (!q.isEmpty()) {
            State cur = q.poll();

            // check goal
            if (cur.x == tx && cur.y == ty && cur.orientation == to) {
                return cur.steps;
            }

            // try sliding in 4 directions
            for (int[] d : dirs) {
                int nx = cur.x + d[0];
                int ny = cur.y + d[1];
                if (canMove(nx, ny, cur.orientation)) {
                    if (!visited[nx][ny][cur.orientation]) {
                        visited[nx][ny][cur.orientation] = true;
                        q.add(new State(nx, ny, cur.orientation, cur.steps + 1));
                    }
                }
            }

            // try rotation
            int no = 1 - cur.orientation; // new orientation
            if (canRotate(cur.x, cur.y)) {
                if (!visited[cur.x][cur.y][no]) {
                    visited[cur.x][cur.y][no] = true;
                    q.add(new State(cur.x, cur.y, no, cur.steps + 1));
                }
            }
        }
        return -1;
    }

    // check if sofa can occupy (x,y) with given orientation
    static boolean canMove(int x, int y, int o) {
        if (o == 0) { // horizontal
            if (y + 1 >= N)
                return false;
            return isFree(x, y) && isFree(x, y + 1);
        } else { // vertical
            if (x + 1 >= M)
                return false;
            return isFree(x, y) && isFree(x + 1, y);
        }
    }

    // check if rotation possible inside 2x2 free block
    static boolean canRotate(int x, int y) {
        if (x + 1 >= M || y + 1 >= N)
            return false;
        return isFree(x, y) && isFree(x + 1, y) && isFree(x, y + 1) && isFree(x + 1, y + 1);
    }

    static boolean isFree(int x, int y) {
        if (x < 0 || x >= M || y < 0 || y >= N)
            return false;
        return grid[x][y] != 'H';
    }
}
