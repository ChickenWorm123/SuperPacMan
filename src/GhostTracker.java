import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class GhostTracker {

    public enum Dir {
        UP(-1, 0), DOWN(1, 0), LEFT(0, -1), RIGHT(0, 1);
        final int dr, dc;

        Dir(int dr, int dc) {
            this.dr = dr;
            this.dc = dc;
        }

        Dir opposite() {
            return switch (this) {
                case UP -> DOWN;
                case DOWN -> UP;
                case LEFT -> RIGHT;
                case RIGHT -> LEFT;
            };
        }
    }

    public static Dir chooseNextDirGreedy(char[][] grid, int r, int c, Dir currentDir, int targetR, int targetC) {
        Dir bestDir = null;
        int bestDist = Integer.MAX_VALUE;
        List<Dir> candidates = new ArrayList<>();

        for (Dir d : Dir.values()) {
            if (currentDir != null && d == currentDir.opposite()) continue;
            int nr = r + d.dr;
            int nc = c + d.dc;
            if (isWalkable(grid, nr, nc)) {
                candidates.add(d);
                int dist = Math.abs(targetR - nr) + Math.abs(targetC - nc);
                if (dist < bestDist) {
                    bestDist = dist;
                    bestDir = d;
                }
            }
        }

        // Dead end fallback: allow reversing if trapped
        if (candidates.isEmpty() && currentDir != null) {
            Dir rev = currentDir.opposite();
            if (isWalkable(grid, r + rev.dr, c + rev.dc)) {
                return rev;
            }
        }

        // Returns null if completely boxed in, preventing wall entry
        return bestDir;
    }

    // Use BFS when ghosts must navigate around long walls/U-turns
    public static Dir chooseNextDirBfs(char[][] grid, int startR, int startC, Dir currentDir, int targetR, int targetC) {
        int rows = grid.length, cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        Dir[][] firstMove = new Dir[rows][cols];
        Queue<int[]> q = new ArrayDeque<>();

        for (Dir d : Dir.values()) {
            if (currentDir != null && d == currentDir.opposite()) continue;
            int nr = startR + d.dr;
            int nc = startC + d.dc;
            if (isWalkable(grid, nr, nc) && !visited[nr][nc]) {
                visited[nr][nc] = true;
                firstMove[nr][nc] = d;
                q.add(new int[]{nr, nc});
            }
        }

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int r = curr[0], c = curr[1];
            if (r == targetR && c == targetC) {
                return firstMove[r][c];
            }
            for (Dir d : Dir.values()) {
                int nr = r + d.dr;
                int nc = c + d.dc;
                if (isWalkable(grid, nr, nc) && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    firstMove[nr][nc] = firstMove[r][c];
                    q.add(new int[]{nr, nc});
                }
            }
        }
        return chooseNextDirGreedy(grid, startR, startC, currentDir, targetR, targetC);
    }

    private static boolean isWalkable(char[][] grid, int r, int c) {
        return (r >= 0 && r < grid.length && c >= 0 && c < grid[0].length && grid[r][c] != 'H' && grid[r][c] != 'w');
    }
}
