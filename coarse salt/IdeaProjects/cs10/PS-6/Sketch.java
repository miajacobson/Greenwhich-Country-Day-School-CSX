import java.awt.*;
import java.util.*;

/**
 * Maintains a set of shared graphical shapes
 *
 * @author Chris Bailey-Kellogg, Dartmouth CS 10, Fall 2012; revised Winter 2014
 * @authore CBK, Fall 2016, overhauled to use a map of ids explicitly, rather than implicitly via a list
 */

public class Sketch {
    private TreeMap<Integer, Shape> id2shape;
    private int nextId = 1;

    public Sketch() {
        id2shape = new TreeMap<Integer, Shape>();
    }

    public interface ShapeAction {
        public void handleShape(int id, Shape s);
    }

    /**
     * Applies the given function to each shape in the sketch
     */
    public synchronized void doForEach(ShapeAction action) {
        for (Map.Entry<Integer, Shape> entry : id2shape.entrySet()) {
            action.handleShape(entry.getKey(), entry.getValue());
        }
    }

    /**
     * Returns the id of a shape containing the point,
     * or -1 if it's not in any shape
     */
    public synchronized int containerId(int x, int y) {
        for (Integer i : id2shape.descendingKeySet()) {
            if (id2shape.get(i).contains(x,y)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Adds the shape to the sketch with the requested id
     */
    public synchronized void doAdd(int id, Shape shape) {
        id2shape.put(id, shape);
    }

    /**
     * Adds the shape to the sketch with a new id, which is returned
     */
    public synchronized int doNew(Shape shape) {
        int id = nextId;
        id2shape.put(id, shape);
        nextId++;
        return id;
    }

    /**
     * Deletes a shape from the sketch
     * @param id
     */
    public synchronized void doDelete(int id) {
        if (id2shape.containsKey(id)) id2shape.remove(id);
    }

    /**
     * Sets the shape of the given index to the given color
     */
    public synchronized void doRecolor(int id, Color color) {
        if (id2shape.containsKey(id)) id2shape.get(id).setColor(color);
    }

    /**
     * Moves the shape of the given index by the given step
     */
    public synchronized void doMoveBy(int id, int dx, int dy) {
        if (id2shape.containsKey(id)) id2shape.get(id).moveBy(dx, dy);
    }
}
