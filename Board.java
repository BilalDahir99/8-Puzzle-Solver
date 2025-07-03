import java.util.ArrayList;

public class Board {
    private final int[][] tiles;
    private final int n;
    private int hamming = -1;
    private int manhattan = -1;

    public Board(int[][] tiles) {
        if (tiles == null) throw new IllegalArgumentException();
        this.n = tiles.length;
        this.tiles = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                this.tiles[i][j] = tiles[i][j];
            }
        }
    }

    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append(n).append("\n");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                s.append(String.format("%2d ", tiles[i][j]));
            }
            s.append("\n");
        }
        return s.toString();
    }

    public int dimension() {
        return n;
    }

    public int hamming() {
        if (hamming != -1) return hamming;
        hamming = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (tiles[i][j] != 0 && tiles[i][j] != i * n + j + 1) {
                    hamming++;
                }
            }
        }
        return hamming;
    }

    public int manhattan() {
        if (manhattan != -1) return manhattan;
        manhattan = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (tiles[i][j] != 0) {
                    int goalRow = (tiles[i][j] - 1) / n;
                    int goalCol = (tiles[i][j] - 1) % n;
                    manhattan += Math.abs(i - goalRow) + Math.abs(j - goalCol);
                }
            }
        }
        return manhattan;
    }

    public boolean isGoal() {
        return hamming() == 0;
    }

    public boolean equals(Object y) {
        if (y == this) return true;
        if (y == null || !(y instanceof Board)) return false;
        Board that = (Board) y;
        if (this.n != that.n) return false;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (this.tiles[i][j] != that.tiles[i][j]) return false;
            }
        }
        return true;
    }

    public Iterable<Board> neighbors() {
        ArrayList<Board> neighbors = new ArrayList<>();
        int blankRow = 0, blankCol = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (tiles[i][j] == 0) {
                    blankRow = i;
                    blankCol = j;
                    break;
                }
            }
        }
        if (blankRow > 0) {
            neighbors.add(createNeighbor(blankRow, blankCol, blankRow - 1, blankCol));
        }
        if (blankRow < n - 1) {
            neighbors.add(createNeighbor(blankRow, blankCol, blankRow + 1, blankCol));
        }
        if (blankCol > 0) {
            neighbors.add(createNeighbor(blankRow, blankCol, blankRow, blankCol - 1));
        }
        if (blankCol < n - 1) {
            neighbors.add(createNeighbor(blankRow, blankCol, blankRow, blankCol + 1));
        }
        return neighbors;
    }

    private Board createNeighbor(int blankRow, int blankCol, int newRow, int newCol) {
        int[][] newTiles = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                newTiles[i][j] = tiles[i][j];
            }
        }
        newTiles[blankRow][blankCol] = newTiles[newRow][newCol];
        newTiles[newRow][newCol] = 0;
        return new Board(newTiles);
    }

    public Board twin() {
        int[][] twinTiles = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                twinTiles[i][j] = tiles[i][j];
            }
        }
        int row1 = 0, col1 = 0, row2 = 0, col2 = 1;
        if (twinTiles[row1][col1] == 0 || twinTiles[row2][col2] == 0) {
            row1 = n - 1;
            col1 = n - 1;
            row2 = n - 1;
            col2 = n - 2;
        }
        int temp = twinTiles[row1][col1];
        twinTiles[row1][col1] = twinTiles[row2][col2];
        twinTiles[row2][col2] = temp;
        return new Board(twinTiles);
    }

    public static void main(String[] args) {
        int[][] tiles = {{1, 0}, {2, 3}};
        Board board = new Board(tiles);
        System.out.println(board);
        System.out.println(board.hamming());
        System.out.println(board.manhattan());
        System.out.println(board.isGoal());
    }
}
