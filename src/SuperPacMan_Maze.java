import java.util.*;

public class SuperPacMan_Maze {
    // Grid dimensions (must be odd numbers for wall/path carving)
    private static final int r = 29;
    private static final int c = 31;

    // Tile characters
    private static final char w = 'H';
    private static final char d = '.';
    private static final char p = 'o';
    private static final char s = 'S';
    private static final char e = 's';
    private static final char pm = 'p';
    private static final char gr = 'g';
    private static final char go = 'q';
    private static final char gc = 'c';
    private static final char gp = 'l';
    private static final char t = 'w';
    private static final char k = 'k';

    private char[][] grid;
    private Random rand = new Random();

    public SuperPacMan_Maze() {
        grid = new char[r][c];
        generateMaze();
    }
    public char[][] getGrid()
    {
        return grid;
    }
    private void generateMaze() {
        for (int i = 0; i < r; i++) {
            Arrays.fill(grid[i], w);
        }


        int m = c / 2;

        carve(1, 1, m);

        removeEnds(m);

        for (int i = 0; i < r; i++) {
            for (int l = 0; l < m; l++) {
                grid[i][c - 1 - l] = grid[i][l];
            }
        }


        addBox(r / 2, m);
        addSides(r / 2);


        placeEntities();
        placeKeys();
    }

    private void carve(int rows, int cols, int maxCol) {
        grid[rows][cols] = d;

        int[][] motion = {{-2, 0}, {2, 0}, {0, -2}, {0, 2}};
        Collections.shuffle(Arrays.asList(motion), rand);

        for (int[] v : motion) {
            int nr = rows + v[0];
            int nc = cols + v[1];


            if (nr > 0 && nr < r - 1 && nc > 0 && nc <= maxCol) {
                if (grid[nr][nc] == w) {

                    grid[rows + v[0] / 2][cols + v[1] / 2] = d;
                    carve(nr, nc, maxCol);
                }
            }
        }
    }

    private void removeEnds(int maxCol) {
        for (int i = 1; i < r - 1; i += 2) {
            for (int l = 1; l <= maxCol; l += 2) {
                if (grid[i][l] == d) {
                    int walls = countWalls(i, l);

                    if (walls >= 2) {
                        openWall(i, l, maxCol);
                    }
                }
            }
        }
    }

    private int countWalls(int rows, int cols) {
        int count = 0;
        if (grid[rows - 1][cols] == w) count++;
        if (grid[rows + 1][cols] == w) count++;
        if (grid[rows][cols - 1] == w) count++;
        if (grid[rows][cols + 1] == w) count++;
        return count;
    }

    private void openWall(int rows, int cols, int maxCol) {
        int[][] motion = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        Collections.shuffle(Arrays.asList(motion), rand);
        for (int[] v : motion) {
            int nr = rows + v[0];
            int nc = cols + v[1];
            if (nr > 0 && nr < r - 1 && nc > 0 && nc <= maxCol && grid[nr][nc] == w) {
                grid[nr][nc] = d;
                break;
            }
        }
    }

    private void addBox(int midR, int midC) {
        for (int i = midR - 1; i <= midR + 1; i++) {
            for (int l = midC - 3; l <= midC + 3; l++) {
                grid[i][l] = w;
            }
        }

        grid[midR][midC] = e;
        grid[midR][midC - 2] = gc;
        grid[midR][midC - 1] = gr;
        grid[midR][midC + 1] = gp;
        grid[midR][midC + 2] = go;
        grid[midR - 1][midC] = '-';
        grid[midR - 2][midC] = '-';
    }

    private void addSides(int midR) {
        grid[midR][0] = t;
        grid[midR][1] = e;
        grid[midR][c - 1] = t;
        grid[midR][c - 2] = e;
    }

    private void placeEntities() {
        // Power pellets near the corners
        grid[1][1] = p;
        grid[1][c - 2] = p;
        grid[r - 2][1] = p;
        grid[r - 2][c - 2] = p;

        // Pac-Man starting position near bottom center
        grid[(r / 2) + 5][c / 2] = pm;
        grid[(r / 2) + 5][c / 2 + 1] = d;
        grid[(r / 2) + 6][c / 2] = d;
        grid[(r / 2) + 4][c / 2] = d;
        grid[(r / 2) + 5][c / 2 - 1] = d;
        for (int i = 16; i < r-1; i++)
        {
            for (int l = 2; l < c/2; l++)
            {
                if (grid[i][l] == d && grid[i+1][l+1] == w && grid[i-1][l-1] == w && grid[i-1][l+1] == w && grid[i+1][l-1] == w)
                {
                    grid[i][l] = s;
                    grid[i][c-l-1] = s;
                    if (grid[i+1][l] != w)
                    {
                        grid[i+1][l] = t;
                        grid[i+1][c-l-1] = t;
                    }
                    if (grid[i-1][l] != w)
                    {
                        grid[i-1][l] = t;
                        grid[i-1][c-l-1] = t;
                    }
                    if (grid[i][l+1] != w)
                    {
                        grid[i][l+1] = t;
                        grid[i][c-l-1-1] = t;
                    }
                    if (grid[i][l-1] != w)
                    {
                        grid[i][l-1] = t;
                        grid[i][c-l+1-1] = t;
                    }
                    l = 200;
                    i = 200;
                }
            }
        }
        char[] q = new char[] {'1','2','3','4','5','6','0','R','1','2','3','4','5','6','0','1','2','0'};
        char[] W = new char[] {'7','8','9','7','7','8'};
        char z = q[(int)(Math.random()*18)];
        if(z == 'R') {
             z = W[(int)(Math.random()*6)];
        }
        for (int i = 12; i < 19; i++)
        {
            grid[grid.length-2][i] = z;
        }
        int times = 0;
        while (times < 6)
        {
            z = q[(int)(Math.random()*18)];
            if(z == 'R') {
                z = W[(int)(Math.random()*6)];
            }
            int row = (int)(Math.random()*28)+1;
            int col = (int)(Math.random()*15)+1;
            if (grid[row][col] == d)
            {
                grid[row][col] = z;
                times++;
            }
        }
        times = 0;
        while (times < 6)
        {
            z = q[(int)(Math.random()*18)];
            if(z == 'R') {
                z = W[(int)(Math.random()*6)];
            }
            int row = (int)(Math.random()*28)+1;
            int col = (int)(Math.random()*15)+16;
            if (grid[row][col] == d)
            {
                grid[row][col] = z;
                times++;
            }
        }
    }
    private void placeKeys()
    {
        while (checkKey() < 2)
        {
            int row = (int)(Math.random()*28)+1;
            int col = (int)(Math.random()*15)+1;
            if (grid[row][col] == d)
            {
                grid[row][col] = k;
            }
        }
        while (check2Key() < 2)
        {
            int row = (int)(Math.random()*28)+1;
            int col = (int)(Math.random()*15)+16;
            if (grid[row][col] == d)
            {
                grid[row][col] = k;
            }
        }
    }
    public int getR()
    {
        return r;
    }
    public int getC()
    {
        return c;
    }
    private int checkKey()
    {
        int check = 0;
        for (int i = 0; i < r; i++)
        {
            for (int l = 0; l < c/2; l++)
            {
                if (grid[i][l] == k)
                    check++;
            }
        }
        return check;
    }
    private int check2Key()
    {
        int check = 0;
        for (int i = 0; i < r; i++)
        {
            for (int l = c/2 + 1; l < c-1;l++)
            {
                if (grid[i][l] == k)
                    check++;
            }
        }
        return check;
    }

    public String toString() {
        String str = "";
        for (int i = 0; i < r; i++) {
            for (int l = 0; l < c; l++) {
                str += grid[i][l] + " ";
            }
            str += "\n";
        }
        return str;
    }
}


