import java.util.*;

public class DijkstraGridPath {
    static class Cell {
        int row, col;
        boolean wall = false;
        boolean visited = false;
        Cell parent = null;
        Cell(int r, int c) { row = r; col = c; }
    }

    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter grid rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter grid cols: ");
        int cols = sc.nextInt();
        Cell[][] grid = new Cell[rows][cols];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                grid[i][j] = new Cell(i, j);

        System.out.print("Enter start node (row col): ");
        int sr = sc.nextInt(), scn = sc.nextInt();
        System.out.print("Enter end node (row col): ");
        int er = sc.nextInt(), ecn = sc.nextInt();

        System.out.println("Enter wall positions (row col), -1 -1 to stop:");
        while (true) {
            int wr = sc.nextInt(), wc = sc.nextInt();
            if (wr == -1 && wc == -1) break;
            if (wr >= 0 && wr < rows && wc >= 0 && wc < cols && !(wr == sr && wc == scn) && !(wr == er && wc == ecn))
                grid[wr][wc].wall = true;
        }

        boolean found = dijkstra(grid, rows, cols, sr, scn, er, ecn);
        printGrid(grid, rows, cols, sr, scn, er, ecn, found);
    }

    // Dijkstra's algorithm for grid
    static boolean dijkstra(Cell[][] grid, int rows, int cols, int sr, int scn, int er, int ecn) throws InterruptedException {
        PriorityQueue<Cell> pq = new PriorityQueue<>(Comparator.comparingInt(c -> dist(c, sr, scn)));
        grid[sr][scn].visited = true;
        pq.add(grid[sr][scn]);
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        while (!pq.isEmpty()) {
            Cell curr = pq.poll();
            System.out.println("Visiting (" + curr.row + "," + curr.col + ")");
            Thread.sleep(300);
            if (curr.row == er && curr.col == ecn) return true;
            for (int d = 0; d < 4; d++) {
                int nr = curr.row + dr[d], nc = curr.col + dc[d];
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols) {
                    Cell neighbor = grid[nr][nc];
                    if (!neighbor.wall && !neighbor.visited) {
                        neighbor.visited = true;
                        neighbor.parent = curr;
                        pq.add(neighbor);
                    }
                }
            }
        }
        return false;
    }

    // Print the grid with path
    static void printGrid(Cell[][] grid, int rows, int cols, int sr, int scn, int er, int ecn, boolean found) {
        char[][] out = new char[rows][cols];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                out[i][j] = grid[i][j].wall ? 'X' : '.';
        if (found) {
            Cell curr = grid[er][ecn].parent;
            while (curr != null && !(curr.row == sr && curr.col == scn)) {
                out[curr.row][curr.col] = 'P';
                curr = curr.parent;
            }
            out[sr][scn] = 'S';
            out[er][ecn] = 'E';
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++)
                    System.out.print(out[i][j] + " ");
                System.out.println();
            }
        } else {
            out[sr][scn] = 'S';
            out[er][ecn] = 'E';
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++)
                    System.out.print(out[i][j] + " ");
                System.out.println();
            }
            System.out.println("No Path Found!");
        }
    }

    // Manhattan distance for priority
    static int dist(Cell c, int sr, int scn) {
        return Math.abs(c.row - sr) + Math.abs(c.col - scn);
    }
}
