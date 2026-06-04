import java.awt.*;
import java.util.List;
import java.util.ArrayList;

/**
 * Using a quadtree for collision detection
 * @author Jane Rathbun, Dartmouth CS10, Winter 2025
 * @author Mia Jacobson, Dartmouth CS10, Winter 2025
 */

public class CollisionGUI extends InteractiveGUI {
	private static final int width=800, height=600;		// size of the window
	private List<MovingPoint> points;					// all the points
	private List<MovingPoint> colliders;				// the points that collided at this time
	private char collisionHandler = 'c';				// when there's a collision, 'c'olor them, or 'd'estroy them
	private int delay = 100;							// timer control

	public CollisionGUI() {
		super("super-collider", width, height);

		points = new ArrayList<MovingPoint>();

		// Timer drives the animation.
		startTimer();
	}

	/**
	 * Adds a point at the (x,y) location
	 */
	private void add(int x, int y) {
		points.add(new MovingPoint(x,y,width,height));
	}

	/**
	 * InteractiveGUI method, here creating a new point
	 */
	@Override
	public void handleMousePress(int x, int y) {
		add(x,y);
		repaint();
	}

	/**
	 * InteractiveGUI method
	 */
	@Override
	public void handleKeyPress(char k) {
		if (k == 'f') { // faster
			if (delay>1) delay /= 2;
			setTimerDelay(delay);
			System.out.println("delay:"+delay);
		}
		else if (k == 's') { // slower
			delay *= 2;
			setTimerDelay(delay);
			System.out.println("delay:"+delay);
		}
		else if (k == 'r') { // add some new points at random positions
			for (int i=0; i<10; i++) {
				add((int)(width*Math.random()), (int)(height*Math.random()));
			}
			repaint();
		}
		else if (k == 'c' || k == 'd') { // control how collisions are handled
			collisionHandler = k;
			System.out.println("collision:"+k);
		}
	}

	/**
	 * InteractiveGUI method, here drawing all the points and then re-drawing the colliders in red
	 */
	@Override
	public void draw(Graphics g) {
		// Ask all the points to draw themselves.
		g.setColor(Color.BLACK);
		if (points != null) {
			for (MovingPoint point : points) {
				point.draw(g);
			}
		}
		// Ask the colliders to draw themselves in red.
		if (colliders != null) {
			g.setColor(Color.RED);
			for (MovingPoint point : colliders) {
				point.draw(g);
			}
		}

	}

	/**
	 * Sets colliders to include all points in contact with another point
	 */
	private void findColliders() {
		colliders = new ArrayList<>();

		if (points == null || points.size()< 2) return;

		//built qt of all points
		PointQuadtree<MovingPoint> movingQT = new PointQuadtree<>(points.get(0),0,0,width,height);

		for (int i = 1; i < points.size(); i++){
			movingQT.insert(points.get(i));
		}

		// find collisions
		for(MovingPoint p: points){

			double r = 2 * p.getR(); // collides if the two centers are within 2r of eachother
			List<MovingPoint> nearby = movingQT.findInCircle(p.getX(),p.getY(),r);

			for(MovingPoint p2 : nearby){
				if( p == p2) continue; //ignore self

				//add p if its not already in colliders
				boolean seenP = false;
				for(MovingPoint x: colliders){
					if (x == p){
						seenP = true;
						break;
					}
				}
				if (!seenP) colliders.add(p);

				// add q if not already in colliders
				boolean seenP2 = false;
				for (MovingPoint x : colliders) {
					if (x == p2) {
						seenP2 = true;
						break;
					}
				}
				if (!seenP2) colliders.add(p2);
			}
		}

	}

	/**
	 * InteractiveGUI method, here moving all the points and checking for collisions
	 */
	@Override
	public void handleTimer() {
		// Ask all the points to move themselves.
		for (MovingPoint point : points) {
			point.move();
		}
		// Check for collisions
		if (points.size() > 0) {
			findColliders();

			if (collisionHandler=='d') {
				points.removeAll(colliders);
				colliders = null;
			}
		}
		// Now update the drawing
		repaint();
	}

	public static void main(String[] args) {
		new CollisionGUI();
	}
}
