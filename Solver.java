import edu.princeton.cs.algs4.MinPQ;
import edu.princeton.cs.algs4.Stack;
import java.util.Comparator;

public class Solver {
    private final Node goalNode;
    private final boolean isSolvable;

    private class Node {
        Board board;
        int moves;
        Node previous;
        int priority;

        Node(Board board, int moves, Node previous) {
            this.board = board;
            this.moves = moves;
            this.previous = previous;
            this.priority = board.manhattan() + moves;
        }
    }

    public Solver(Board initial) {
        if (initial == null) throw new IllegalArgumentException();
        MinPQ<Node> mainPQ = new MinPQ<>(Comparator.comparingInt(n -> n.priority));
        MinPQ<Node> twinPQ = new MinPQ<>(Comparator.comparingInt(n -> n.priority));
        mainPQ.insert(new Node(initial, 0, null));
        twinPQ.insert(new Node(initial.twin(), 0, null));

        Node minMain = null;
        Node minTwin = null;
        while (true) {
            minMain = mainPQ.delMin();
            if (minMain.board.isGoal()) {
                goalNode = minMain;
                isSolvable = true;
                break;
            }
            minTwin = twinPQ.delMin();
            if (minTwin.board.isGoal()) {
                goalNode = null;
                isSolvable = false;
                break;
            }
            for (Board neighbor : minMain.board.neighbors()) {
                if (minMain.previous == null || !neighbor.equals(minMain.previous.board)) {
                    mainPQ.insert(new Node(neighbor, minMain.moves + 1, minMain));
                }
            }
            for (Board neighbor : minTwin.board.neighbors()) {
                if (minTwin.previous == null || !neighbor.equals(minTwin.previous.board)) {
                    twinPQ.insert(new Node(neighbor, minTwin.moves + 1, minTwin));
                }
            }
        }
    }

    public boolean isSolvable() {
        return isSolvable;
    }

    public int moves() {
        if (!isSolvable) return -1;
        return goalNode.moves;
    }

    public Iterable<Board> solution() {
        if (!isSolvable) return null;
        Stack<Board> solution = new Stack<>();
        Node current = goalNode;
        while (current != null) {
            solution.push(current.board);
            current = current.previous;
        }
        return solution;
    }

    public static void main(String[] args) {
        int[][] tiles = {{1, 2, 3}, {4, 5, 6}, {7, 8, 0}};
        Board initial = new Board(tiles);
        Solver solver = new Solver(initial);
        System.out.println("Solvable: " + solver.isSolvable());
        System.out.println("Moves: " + solver.moves());
        for (Board board : solver.solution()) {
            System.out.println(board);
        }
    }
}
