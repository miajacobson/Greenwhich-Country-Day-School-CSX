/**
 * Direction - defines movements of player about grid
*
 * @author Mia Jacobson 2026
 */

public enum Direction {
    UP('k', -1, 0),
    DOWN('j', 1, 0),
    LEFT('h', 0, -1),
    RIGHT('l', 0, 1),
    UP_LEFT('y', -1, -1),
    UP_RIGHT('u', -1, 1),
    DOWN_LEFT('b', 1, -1),
    DOWN_RIGHT('n', 1, 1);

    private final char marker;
    private final int rowChange;
    private final int colChange;

    Direction(char marker, int rowChange, int colChange) {
        this.marker = marker;
        this.rowChange = rowChange;
        this.colChange = colChange;
    }

    public char getMarker() {
        return marker;
    }

    public int getRowChange() {
        return rowChange;
    }

    public int getColChange() {
        return colChange;
    }
}

