import java.awt.*;
import java.util.ArrayList;

/**
 * A rectangle-shaped Shape
 * Defined by an upper-left corner (x1,y1) and a lower-right corner (x2,y2)
 * with x1<=x2 and y1<=y2
 *
 * @author Chris Bailey-Kellogg, Dartmouth CS 10, Fall 2012
 * @author CBK, updated Fall 2016
 * @author Tim Pierson Dartmouth CS 10, provided for Winter 2025
 */
public class Rectangle implements Shape {
	// TODO: YOUR CODE HERE

	Point p1;
	Point p2;
	Color color;

	int x1; //x coordinate of p1
	int y1; //y coordinate of p1
	int x2; //x coordinate of p2
	int y2; //y coordinate of p2

	public Rectangle(Point p1, Point p2, Color color){
		this.color = color;
		this.p1 = p1;
		this.p2 = p2;
		setCorners(p1,p2);
	}

	// for start rectangle
	public Rectangle(Point p1, Color color) {
		this.color = color;
		setCorners(p1, p1);
	}

	@Override
	public void moveBy(int dx, int dy) {
		x1 += dx;
		y1 += dy;
		x2 += dx;
		y2 += dy;
	}


	public void setCorners(Point p1, Point p2){
		x1 = Math.min(p1.x, p2.x);
		y1 = Math.min(p1.y, p2.y);
		x2 = Math.max(p1.x, p2.x);
		y2 = Math.max(p1.y, p2.y);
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
		if (x1<x && x<x2 && y1<y && y<y2){
			return true;
		}
		return false;
	}

	@Override
	public void draw(Graphics g) {
		g.setColor(color);
		g.fillRect(x1, y1, x2 - x1, y2 - y1);
	}

	public String toString() {
		return "rectangle " + x1 + " " + y1 + " " + x2 + " " + y2 + " " + color.getRGB();

	}
}
