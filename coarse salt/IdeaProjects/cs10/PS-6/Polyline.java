import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

/**
 * A multi-segment Shape, with straight lines connecting "joint" points -- (x1,y1) to (x2,y2) to (x3,y3) ...
 *
 * @author Chris Bailey-Kellogg, Dartmouth CS 10, Spring 2016
 * @author CBK, updated Fall 2016
 * @author Tim Pierson Dartmouth CS 10, provided for Winter 2025
 */
public class Polyline implements Shape {
	// TODO: YOUR CODE HERE

	ArrayList<Point> points;
	Color color;

	public Polyline(Point p1, Color color){
		points = new ArrayList<Point>();
		points.add(new Point(p1));
		this.color = color;
	}

	// constructor for a list of points
	public Polyline(ArrayList<Point> pts, Color color) {
		points = new ArrayList<Point>();
		for (Point p : pts) {
			points.add(new Point(p));
		}
		this.color = color;
	}

	public void addPoint(Point p) {
		points.add(new Point(p));
	}



	@Override
	public void moveBy(int dx, int dy) {
		for (Point p1:points){
			p1.x += dx;
			p1.y += dy;
		}
	}

	@Override
	public Color getColor() {
		return color;
	}

	@Override
	public void setColor(Color color) {
		this.color = color;
	}

	@Override
	public boolean contains(int x, int y) {
		for (int i = 0; i<points.size()-1; i++){
			double distance = Segment.pointToSegmentDistance(x,y,points.get(i).x,points.get(i).y, points.get(i+1).x,points.get(i+1).y);
			if (distance<3){
				return true;
			}
		}
		return false;
	}

	@Override
	public void draw(Graphics g) {
		g.setColor(color);
		for (int i = 0; i<points.size()-1; i++){
			g.drawLine(points.get(i).x,points.get(i).y, points.get(i+1).x,points.get(i+1).y);
		}
	}

	@Override
	public String toString() {
		String msg = "polyline " + points.size();
		for (Point p : points) {
			msg += " " + p.x + " " + p.y;
		}
		msg += " " + color.getRGB();
		return msg;
	}
}
