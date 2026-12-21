/**
 * Position - defines position on a map
 *
 * @author Mia Jacobson 2026
 */


public class Position {
    private final int row;
    private final int col;

    public Position(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() {
            return row; 
    }
        public int getCol() {
            return col;
        }

public Position newPosition(Direction direction){ //gets new position based on magnitude of direction
    return new Position(this.row + direction.getRowChange(), this.col + direction.getColChange());
}
 
    @Override
    public boolean equals(Object other) {
        if (!(other instanceof Position)) {
            return false;
        }
        Position p = (Position) other;
        return row == p.row && col == p.col;
    }

    @Override
    public int hashCode() {
        return row + col;
    }
}