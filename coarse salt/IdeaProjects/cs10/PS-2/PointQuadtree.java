import java.awt.geom.Point2D;
import java.sql.Array;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * A point quadtree: stores an element at a 2D position, with children at the subdivided quadrants
 * E extends Point2D to ensure whatever the PointQuadTree holds implements getX and getY
 * @author Mia Jacobson, Dartmouth CS10, Winter 2025
 * @author Jane Rathbun, Dartmouth CS10, Winter 2025
 *
 */
		public class PointQuadtree<E extends Point2D> {
			private E point;							// the point anchoring this node
			private int x1, y1;							// upper-left corner of the region
			private int x2, y2;							// bottom-right corner of the region
			private PointQuadtree<E> c1, c2, c3, c4;	// children

			/**
			 * Initializes a leaf quadtree, holding the point in the rectangle
			 */
			public PointQuadtree(E point, int x1, int y1, int x2, int y2) {
				this.point = point;
				this.x1 = x1; this.y1 = y1; this.x2 = x2; this.y2 = y2;
			}

			// Getters
			public E getPoint() { return point; }
			public int getX1() { return x1; }
			public int getY1() { return y1; }
			public int getX2() { return x2; }
			public int getY2() { return y2; }

			/**
			 * Returns the child (if any) at the given quadrant, 1-4
			 * @param quadrant	1 through 4
			 * @return child for quadrant
			 */
			public PointQuadtree<E> getChild(int quadrant) {
				if (quadrant==1) return c1;
				if (quadrant==2) return c2;
				if (quadrant==3) return c3;
				if (quadrant==4) return c4;
				return null;
			}

			/**
			 * Returns whether there is a child at the given quadrant, 1-4
			 * @param quadrant	1 through 4
			 */
			public boolean hasChild(int quadrant) {
				return (quadrant==1 && c1!=null) || (quadrant==2 && c2!=null) || (quadrant==3 && c3!=null) || (quadrant==4 && c4!=null);
			}

			/**
			 * Inserts the point into the tree
			 */
			public void insert(E p2) {
				int px = (int) p2.getX();
				int py = (int) p2.getY();
				int x  = (int) point.getX();
				int y  = (int) point.getY();

				// c1- upper-right
				if (px >= x && py < y) {
					if (c1 != null) c1.insert(p2);
					else c1 = new PointQuadtree<E>(p2, x, y1, x2, y);
				}
				// c2- upper-left
				else if (px < x && py < y) {
					if (c2 != null) c2.insert(p2);
					else c2 = new PointQuadtree<E>(p2, x1, y1, x, y);
				}
				// c3- lower-left
				else if (px < x && py >= y) {
					if (c3 != null) c3.insert(p2);
					else c3 = new PointQuadtree<E>(p2, x1, y, x, y2);
				}
				// c4- lower-right
				else { // px >= x && py >= y
					if (c4 != null) c4.insert(p2);
					else c4 = new PointQuadtree<E>(p2, x, y, x2, y2);
				}
			}

			public String toString() {
				return toStringHelper(this, "", "");
			}

			/**
			 * Recursively constructs a String representation of the tree from this node,
			 * starting with the given indentation and indenting further going down the tree
			 */
			public String toStringHelper(PointQuadtree node, String indent, String childIndent) {
				String res = indent + node.point + "\n";
				if (node.c1 != null) res += toStringHelper(node.c1, childIndent + "├── ", childIndent + "│   ");
				if (node.c2 != null) res += toStringHelper(node.c2, childIndent + "├── ", childIndent + "│   ");
				if (node.c3 != null) res += toStringHelper(node.c3, childIndent + "├── ", childIndent + "│   ");
				if (node.c4 != null) res += toStringHelper(node.c4, childIndent + "└── ", childIndent + "    ");
				return res;
			}

			/**
			 * Finds the number of points in the quadtree (including its descendants)
			 */
			public int size() {
				int counter = 1;

				if (c1 != null) counter += c1.size();
				if (c2 != null) counter += c2.size();
				if (c3 != null) counter += c3.size();
				if (c4 != null) counter += c4.size();

				return counter;
			}

			/**
			 * Builds a list of all the points in the quadtree (including its descendants)
			 * @return List with all points in the quadtree
			 */
			public List<E> allPoints() {
				List <E> points = new ArrayList<>();
				points.add(point);
				if (c1 != null) c1.allPoints();
				if (c2 != null) c2.allPoints();
				if (c3 != null) c3.allPoints();
				if (c4 != null) c4.allPoints();

				return points;
			}


	/**
	 * Uses the quadtree to find all points within the circle
	 * @param cx	circle center x
	 * @param cy  	circle center y
	 * @param cr  	circle radius
	 * @return    	the points in the circle (and the qt's rectangle)
	 */
	public List<E> findInCircle(double cx, double cy, double cr) { //To find all points within the circle (cx,cy,cr), stored in a tree covering rectangle (x1,y1)-(x2,y2)
		// TODO: YOUR CODE HERE

		List<E> hits = new ArrayList<>();

		double closestX;
		if (cx < x1) closestX = x1;
		else if (cx > x2) closestX = x2;
		else closestX = cx;

		double closestY;
		if (cy < y1) closestY = y1;
		else if (cy > y2) closestY = y2;
		else closestY = cy;

		double dxRect = cx - closestX;
		double dyRect = cy - closestY;

		// if closest point is farther than radius no hits in  subtree
		if (dxRect * dxRect + dyRect * dyRect > (cr*cr)) { // used cr*cr to avoid using.sqrt
			return hits;
		}

		// test for this node's point
		double dxPt = point.getX() - cx;
		double dyPt = point.getY() - cy;
		if (dxPt * dxPt + dyPt * dyPt <= (cr*cr)) {
			hits.add(point);
		}


		if (c1 != null) hits.addAll(c1.findInCircle(cx,cy,cr));
		if (c2 != null) hits.addAll(c2.findInCircle(cx,cy,cr));
		if (c3 != null) hits.addAll(c3.findInCircle(cx,cy,cr));
		if (c4 != null) hits.addAll(c4.findInCircle(cx,cy,cr));

		return hits;

	}
}
