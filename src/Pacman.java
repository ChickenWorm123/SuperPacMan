import java.util.LinkedList;
import java.util.Queue;


public class Pacman extends Entity {
    private int score;
    private char[][] a;
    private static final int TILE_SIZE = 48;
    private static final int TURN_SLACK = 16;   // how far off a lane he can be and still make the turn (max 23)


    public Pacman(int xx, int yy, int sspeed, char[][] v) {
        super(xx, yy, sspeed);
        a = v;
    }


    // ---------- movement ----------


    private boolean canMoveTo(int nx, int ny) {
        if (nx < 0 || ny < 0) return false;
        int right = nx + TILE_SIZE - 1;
        int bottom = ny + TILE_SIZE - 1;
        return isWalkable(a, ny / TILE_SIZE, nx / TILE_SIZE)
                && isWalkable(a, ny / TILE_SIZE, right / TILE_SIZE)
                && isWalkable(a, bottom / TILE_SIZE, nx / TILE_SIZE)
                && isWalkable(a, bottom / TILE_SIZE, right / TILE_SIZE);
    }


    // nearest multiple of 48
    private int nearestLane(int v) {
        int off = v % TILE_SIZE;
        return (off < TILE_SIZE / 2) ? v - off : v + (TILE_SIZE - off);
    }


    // returns true only if he actually moved in the requested direction
    private boolean tryMove(int dx, int dy) {
        int x = getX();
        int y = getY();


        // line up with the nearest lane on the axis we are NOT moving along
        int sx = x, sy = y;
        if (dx != 0) {
            sy = nearestLane(y);
            if (Math.abs(sy - y) > TURN_SLACK) sy = y;
        } else {
            sx = nearestLane(x);
            if (Math.abs(sx - x) > TURN_SLACK) sx = x;
        }


        // first choice: move from the lined-up position (this is what lets him enter gaps)
        if (canMoveTo(sx + dx, sy + dy)) {
            setX(sx + dx);
            setY(sy + dy);
            return true;
        }


        // second choice: straight ahead from where he is (open areas)
        if (canMoveTo(x + dx, y + dy)) {
            setX(x + dx);
            setY(y + dy);
            return true;
        }


        return false;   // blocked: nothing changes
    }


    public boolean moveRight() { return tryMove( getSpeed(), 0); }
    public boolean moveLeft()  { return tryMove(-getSpeed(), 0); }
    public boolean moveUp()    { return tryMove(0, -getSpeed()); }
    public boolean moveDown()  { return tryMove(0,  getSpeed()); }


    public boolean isWalkable(char[][] grid, int r, int c) {
        return r >= 0 && r < grid.length
                && c >= 0 && c < grid[0].length
                && grid[r][c] != 'H'
                && grid[r][c] != 'w';
    }


    // ---------- eating ----------


    public void eat() {
        int row = (getY() + TILE_SIZE / 2) / TILE_SIZE;
        int col = (getX() + TILE_SIZE / 2) / TILE_SIZE;
        if (row < 0 || row >= a.length || col < 0 || col >= a[0].length) return;


        char tile = a[row][col];


        if (tile == '.') {
            score += 10;
            a[row][col] = 's';
        }
        else if (tile == 'o' || tile == 'S') {
            score += 50;
            a[row][col] = 's';
        }
        else if (tile == 'k') {
            bfs(row, col);
        }
    }


    // Finds the nearest door ('w') from the key and opens it
    public void bfs(int r, int c) {
        boolean[][] visited = new boolean[a.length][a[0].length];
        Queue<Integer> q = new LinkedList<>();
        q.add(r);
        q.add(c);
        visited[r][c] = true;


        a[r][c] = 's';   // consume the key


        int[][] dirs = {{0, -1}, {0, 1}, {1, 0}, {-1, 0}};


        while (!q.isEmpty()) {
            r = q.remove();
            c = q.remove();


            for (int[] d : dirs) {
                int nr = r + d[0];
                int nc = c + d[1];


                if (nr >= 0 && nr < a.length && nc >= 0 && nc < a[0].length
                        && !visited[nr][nc] && a[nr][nc] != 'H') {
                    visited[nr][nc] = true;


                    if (a[nr][nc] == 'w') {
                        a[nr][nc] = 's';
                        return;
                    }
                    q.add(nr);
                    q.add(nc);
                }
            }
        }
    }


    // ---------- score ----------


    public int getScore() {
        return score;
    }


    public void addScore(int pts) {
        score += pts;
    }
}

