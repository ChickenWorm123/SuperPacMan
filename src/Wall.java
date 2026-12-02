public class Wall extends Entity {
    // Example constants
    final int TILE_SIZE = 24;
    int[][] maze = {
            {1, 1, 1, 1, 1},
            {1, 0, 0, 0, 1},
            {1, 1, 1, 1, 1}
    };

    public boolean canMove(int nextX, int nextY) {
        // Calculate the grid boundaries of Pac-Man's bounding box
        int leftCol   = nextX / TILE_SIZE;
        int rightCol  = (nextX + TILE_SIZE - 1) / TILE_SIZE;
        int topRow    = nextY / TILE_SIZE;
        int bottomRow = (nextY + TILE_SIZE - 1) / TILE_SIZE;

        // Prevent ArrayIndexOutOfBoundsException at screen edges
        if (topRow < 0 || bottomRow >= maze.length || leftCol < 0 || rightCol >= maze[0].length) {
            return false;
        }

        // Return true only if all four corners land on non-wall tiles (0)
        return maze[topRow][leftCol] != 1 &&
                maze[topRow][rightCol] != 1 &&
                maze[bottomRow][leftCol] != 1 &&
                maze[bottomRow][rightCol] != 1;
    }

}
