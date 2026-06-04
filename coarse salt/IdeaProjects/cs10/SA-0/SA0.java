//CS10 SA-0
//@author Mia Jacobson
//Jan 5, 2026

import java.awt.*;
import java.awt.geom.Point2D;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SA0 {
    public static void main(String[] args) {
        System.out.println("vox clamantis in deserto");
    }
}

//
////
//// * Problem Set 1- mia origional code
//// * Region growing algorithm: finds and holds regions in an image.
//// * Each region is a list of contiguous points with colors similar to a target color.
//// * @author Mia Jacobson, Dartmouth CS10, Winter 2026
//// * @author Jane Rathbun, Dartmouth CS10, Winter 2026
//// */
////
//////imports for RegionFinder
//import java.awt.*;
//        import java.awt.image.*;
//        import java.util.*;
//
//public class RegionFinder {
//    private static final int maxColorDiff = 20;              // how similar a pixel color must be to the target color, to belong to a region
//    private static final int minRegion = 50;                // how many points in a region to be worth considering
//
//    private BufferedImage image;                            // the image in which to find regions
//    private BufferedImage recoloredImage;                   // the image with identified regions recolored
//
//    private ArrayList<ArrayList<Point>> regions;            // a region is a list of points
//    // so the identified regions are in a list of lists of points
//
//    public RegionFinder() {
//        this.image = null;
//    }
//
//    public RegionFinder(BufferedImage image) {
//        this.image = image;
//    }
//
//    public void setImage(BufferedImage image) {
//        this.image = image;
//    }
//
//    public BufferedImage getImage() {
//        return image;
//    }
//
//    public BufferedImage getRecoloredImage() {
//        return recoloredImage;
//    }
//
//    /**
//     * Sets regions to the flood-fill regions in the image, similar enough to the trackColor.
//     * // search neighboring pixels of the pixel you clicked
//     * // compare the color of the region you clicked to the neighboring regions
//     * // then it add together the pixel location of all similar colors to create a region
//     * // process continues until no neighbor-of-neighbor-of... points are the desired color
//     * // this region  is now recognized as the "paintbrush"
//     */
//    public void findRegions(Color targetColor) { //when you mouse click on an object to be your paintbrush, java only picks up that one pixel, so this function searches neighboring pixels to the pixel you clicked by comparing the color of the region you clicked to the neighboring regions. then it adds together the pixel location of all similar colors to create a region that is now recognized as the "paintbrush"
//        // TODO: YOUR CODE HERE
//        int width = image.getWidth();
//        int height = image.getHeight();
//        int radius = 1; //average r row above to r rows below, r cols left to r cols right
//
//        BufferedImage visited = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);// give you a list of lists
//
//        for (int x = 0; x < image.getWidth(); x++) {  //Loop over all the pixels
//            for (int y = 0; y < image.getHeight(); y++) {
//
//                ArrayList<Point> toVisit = new ArrayList<>(); // toVisit list to check neighbors
//                ArrayList<Point> subRegion = new ArrayList<>(); // Start a new region
//
//                if (visited.getRGB(x, y) == 0 && colorMatch(new Color(image.getRGB(x, y)), targetColor)) { //If a pixel is unvisited and of the correct color
//                    visited.setRGB(x, y, 1);
//                    toVisit.add(new Point(x, y));//append point to toVisit
//
//                    while (!toVisit.isEmpty()) {//as long as there's some point in toVisit
//                        for (int ny = Math.max(0, y - radius); ny < Math.min(image.getHeight(), y + 1 + radius); ny++) { //Loop over all its neighbors
//                            for (int nx = Math.max(0, x - radius); nx < Math.min(image.getWidth(), x + 1 + radius); nx++) {
//                                if (visited.getRGB(x, y) == 0 && colorMatch(new Color(image.getRGB(x, y)), targetColor)) { //If a pixel is unvisited and of the correct color
//                                    visited.setRGB(x, y, 1);//change pixel to 1 to indicate "visited"
//                                    Point current = new Point(nx, ny);
//                                    subRegion.add(current); // add point to subRegion
//                                    toVisit.remove(current);
//                                }
//                            }
//                        }
//                    }
//
//                }
//                if (subRegion.size() > minRegion) {
//                    regions.add(subRegion);
//
//                }
//                subRegion.clear();
//
//            }
//        }
//
//    }
//
//
//    /**
//     * Tests whether the two colors are "similar enough" (your definition, subject to the maxColorDiff threshold, which you can vary).
//     */
//    protected static boolean colorMatch(Color c1, Color c2) {
//
//        return ((c1.getRed() - c2.getRed()) <= maxColorDiff && (c1.getGreen() - c2.getGreen()) <= maxColorDiff && (c1.getBlue() - c2.getBlue()) > maxColorDiff); // returns if this statement true or false
//
//        //do not append to region1 list
//        //else do append
//    }
//
//    /**
//     * Returns the largest region detected (if any region has been detected)
//     */
//    public ArrayList<Point> largestRegion() {
//        ArrayList<Point> largest = regions.get(0); //sets first region to largest
//
//        for (ArrayList<Point> r : regions) {
//            if (r.size() > largest.size()) {
//                largest = r;
//            }
//        }
//        return largest;
//    }
//
//    /**
//     * Sets recoloredImage to be a copy of image,
//     * but with each region a uniform random color,
//     * so we can see where they are
//     */
//    public void recolorImage() {
//        // First copy the original
//        recoloredImage = new BufferedImage(image.getColorModel(), image.copyData(null), image.getColorModel().isAlphaPremultiplied(), null);
//        // Now recolor the regions in it
//        Color recolor = new Color(0, 60, 0); //green will be the color of the recolor
//
//        for (ArrayList<Point> r : regions) {
//            for (Point p : r) {
//                recoloredImage.setRGB(p.x, p.y, recolor.getRGB());
//
//            }
//
//        }
//
//
//    }
//}










//////
////// * Problem Set 1- mia origional code
////// * Webcam-based drawing
////// * @author Mia Jacobson, Dartmouth CS10, Winter 2026
////// * @author Jane Rathbun, Dartmouth CS10, Winter 2026
////// */
//
//import java.awt.*;
//        import java.awt.image.BufferedImage;
//import java.util.ArrayList;
//
//public class CamPaint extends VideoGUI {
//    private char displayMode = 'w';			// what to display: 'w': live webcam, 'r': recolored image, 'p': painting
//    private RegionFinder finder;			// handles the finding
//    private Color targetColor;          	// color of regions of interest (set by mouse press)
//    private Color paintColor = Color.blue;	// the color to put into the painting from the "brush"
//    private BufferedImage painting;			// the resulting masterpiece
//
//    /**
//     * Initializes the region finder and the drawing
//     */
//    public CamPaint() {
//        finder = new RegionFinder();
//        clearPainting();
//    }
//
//    /**
//     * Resets the painting to a blank image
//     */
//    protected void clearPainting() {
//        painting = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
//    }
//
//    /**
//     * VideoGUI method, here drawing one of live webcam, recolored image, or painting,
//     * depending on display variable ('w', 'r', or 'p')
//     */
//    @Override
//    public void handleImage() {
//        // TODO: YOUR CODE HERE
//
//        if(image != null && targetColor != null){ // be sure to give the region finder the image and the color (and that those aren't null)
//            finder.setImage(image);
//            finder.findRegions(targetColor);
//            ArrayList<Point> brush = finder.largestRegion(); //plug in calls to your region finder in order to find the largest region
//
//            for(Point p : brush){
//                painting.setRGB(p.x,p.y,paintColor.getRGB());
//            }
//
//        }
//        //VideoGUI method, here drawing one of live webcam, recolored image, or painting, depending on display variable ('w', 'r', or 'p')
//        //key press commands to switch between webcam, recolored image, and canvas
//        if (displayMode == 'w'){
//            setImage1(image);
//        }
//
//        else if (displayMode == 'r'){
//            finder.recolorImage();
//            setImage1((finder.getRecoloredImage()));
//        }
//
//        else if (displayMode == 'p'){
//            setImage(painting);
//        }
//        //super.handleImage(); //what is this?
//
//    }
//
//    /**
//     * Overrides the Webcam method to set the track color.
//     */
//    @Override
//    public void handleMousePress(int x, int y) {
//        // TODO: YOUR CODE HERE
//
//        targetColor = new Color(image.getRGB(x,y));
//
//    }
//
//    /**
//     * Webcam method, here doing various drawing commands
//     */
//    @Override
//    public void handleKeyPress(char k) {
//        if (k == 'p' || k == 'r' || k == 'w') { // display: painting, recolored image, or webcam
//            displayMode = k;
//        }
//        else if (k == 'c') { // clear
//            clearPainting();
//        }
//        else if (k == 'o') { // save the recolored image
//            ImageIOLibrary.saveImage(finder.getRecoloredImage(), "pictures/recolored.png", "png");
//        }
//        else if (k == 's') { // save the painting
//            ImageIOLibrary.saveImage(painting, "pictures/painting.png", "png");
//        }
//        else {
//            System.out.println("unexpected key "+k);
//        }
//    }
//
//    public static void main(String[] args) {
//        new CamPaint();
//    }
//}









//MY original ps-2 quadtree code

//
//import java.awt.geom.Point2D;
//import java.util.ArrayList;
//import java.util.List;
//
///**
// * A point quadtree: stores an element at a 2D position, with children at the subdivided quadrants
// * E extends Point2D to ensure whatever the PointQuadTree holds implements getX and getY
// * @author Tim Pierson, Dartmouth CS10, Winter 2025, based on prior term code
// *
// */
//public class PointQuadtree<E extends Point2D> {
//    private E point;							// the point anchoring this node
//    private int x1, y1;							// upper-left corner of the region
//    private int x2, y2;							// bottom-right corner of the region
//    private PointQuadtree<E> c1, c2, c3, c4;	// children
//
//    /**
//     * Initializes a leaf quadtree, holding the point in the rectangle
//     */
//    public PointQuadtree(E point, int x1, int y1, int x2, int y2) {
//        this.point = point;
//        this.x1 = x1; this.y1 = y1; this.x2 = x2; this.y2 = y2;
//    }
//
//    // Getters
//    public E getPoint() { return point; }
//    public int getX1() { return x1; }
//    public int getY1() { return y1; }
//    public int getX2() { return x2; }
//    public int getY2() { return y2; }
//
//    /**
//     * Returns the child (if any) at the given quadrant, 1-4
//     * @param quadrant	1 through 4
//     * @return child for quadrant
//     */
//    public PointQuadtree<E> getChild(int quadrant) {
//        if (quadrant==1) return c1;
//        if (quadrant==2) return c2;
//        if (quadrant==3) return c3;
//        if (quadrant==4) return c4;
//        return null;
//    }
//
//    /**
//     * Returns whether there is a child at the given quadrant, 1-4
//     * @param quadrant	1 through 4
//     */
//    public boolean hasChild(int quadrant) {
//        return (quadrant==1 && c1!=null) || (quadrant==2 && c2!=null) || (quadrant==3 && c3!=null) || (quadrant==4 && c4!=null);
//    }
//
//    /**
//     * Inserts the point into the tree
//     */
//    public void insert(E p2) {
//        // TODO: YOUR CODE HERE
////		To insert point p, which is at (x',y'), start at the root
////		If (x',y') is in quadrant 1
////		If child 1 exists, then recursively insert p in child 1
////		Else set child 1 to a new tree holding just p and with all children set to null
////		And similarly with the other quadrants / children
//
//        if(p2.getX() > point.getX() && p2.getY() >point.getY()){ //quadrant 1 (top right)
//            if(c1 != null){
//                c1.insert(p2);
//            }
//            else{
//                c1 = new PointQuadtree<E>(p2, point.getX(), y1, x2, point.getY()); //left bound, top bound, right bound, bottom bound
//            }
//            if(p2.getX()< point.getX() && p2.getY() > point.getY()){ //quadrant 2 (top left)
//                if(c2 != null){
//                    c2.insert(p2);
//                }
//                else{
//                    c2 = new PointQuadtree<E>(p2, x1, y1, point.getX(), point.getY());
//                }
//                if(p2.getX() < point.getX() && p2.getY() < point.getY()) { //quadrant 3 (bottom left)
//                    if (c3 != null) {
//                        c3.insert(p2);
//                    } else {
//                        c3 = new PointQuadtree<E>(p2, x1, point.getY(), point.getX(), y2);
//                    }
//
//                    if (p2.getX() > point.getX() && p2.getY() > point.getY()) { //quadrant 4 (bottom right)
//                        if (c4 != null) {
//                            c4.insert(p2);
//                        }
//                        else {
//                            c4 = new PointQuadtree<E>(p2, point.getX(), point.getY(), x2, y2);
//                        }
//                    }
//
//                }
//            }
//
//            public String toString() {
//                return toStringHelper(this, "", "");
//            }
//
//            /**
//             * Recursively constructs a String representation of the tree from this node,
//             * starting with the given indentation and indenting further going down the tree
//             */
//            public String toStringHelper(PointQuadtree node, String indent, String childIndent) {
//                String res = indent + node.point + "\n";
//                if (node.c1 != null) res += toStringHelper(node.c1, childIndent + "├── ", childIndent + "│   ");
//                if (node.c2 != null) res += toStringHelper(node.c2, childIndent + "├── ", childIndent + "│   ");
//                if (node.c3 != null) res += toStringHelper(node.c3, childIndent + "├── ", childIndent + "│   ");
//                if (node.c4 != null) res += toStringHelper(node.c4, childIndent + "└── ", childIndent + "    ");
//                return res;
//            }
//
//            /**
//             * Finds the number of points in the quadtree (including its descendants)
//             */
//            public int size() {
//                // TODO: YOUR CODE HERE
//
//            }
//
//            /**
//             * Builds a list of all the points in the quadtree (including its descendants)
//             * @return List with all points in the quadtree
//             */
//            public java.util.List<E> allPoints() {
//                // TODO: YOUR CODE HERE
//
//            }
//
//            /**
//             * Uses the quadtree to find all points within the circle
//             * @param cx	circle center x
//             * @param cy  	circle center y
//             * @param cr  	circle radius
//             * @return    	the points in the circle (and the qt's rectangle)
//             */
//            public List<E> findInCircle(double cx, double cy, double cr) {
//                // TODO: YOUR CODE HERE
//
//            }
//
//            // TODO: YOUR CODE HERE for any helper methods
//
//        }
//







//MY original find in circle for ps-2 pointquadtree class

///**
// * Uses the quadtree to find all points within the circle
// * @param cx	circle center x
// * @param cy  	circle center y
// * @param cr  	circle radius
// * @return    	the points in the circle (and the qt's rectangle)
// */
//public List<E> findInCircle(double cx, double cy, double cr) { //To find all points within the circle (cx,cy,cr), stored in a tree covering rectangle (x1,y1)-(x2,y2)
//    // TODO: YOUR CODE HERE
//
//    List<E> hits = new ArrayList<>();
//
//    double closestX = 0.0;
//    if (cx < x1) {
//        closestX = x1;
//    }
//    else if (cx > x2) {
//        closestX = x2;
//    }
//
//    double closestY = 0.0;
//    if (cy < y1) {
//        closestY = y1;
//    }
//    else if (cy > y2) {
//        closestY = y2;
//    }
//
//    double c = Math.sqrt((cx-closestX)*(cx-closestX)) + ((cy-closestY)*(cy-closestY)); //pythagorean theorem to find distance between point in rectangle and center of circle (cx,cy)
//    double e = Math.sqrt((cx-point.getX())*(cx-point.getX()) + ((cy-point.getY())*(cy-point.getY())));
//
//    if (c > cr) { //If the edge of the rectangle is NOT in the circle
//        return hits;//end searching for points of rectangles and return list of points
//    }
//
//    else if (e < cr) { //if the point in the rectangle that overlaps the circle is also in the circle
//        hits.add(point); //add point to hits
//
//    }
//
//    if (c1 != null) hits.addAll(c1.findInCircle(cx,cy,cr));
//    if (c2 != null) hits.addAll(c2.findInCircle(cx,cy,cr));
//    if (c3 != null) hits.addAll(c3.findInCircle(cx,cy,cr));
//    if (c4 != null) hits.addAll(c4.findInCircle(cx,cy,cr));
//
//    return hits;
//
//}
//		}











//MY original ps-3 huffman encoder code


//import java.io.BufferedReader;
//import java.io.FileReader;
//import java.io.IOException;
//import java.util.HashMap;
//import java.util.Map;
//
//public class HuffmanEncoder implements Huffman{
//    @Override
//    public Map<Character, Long> countFrequencies(String pathName) throws IOException {
//        Map<Character, Long> frequency = new HashMap<Character,Long>();
//        BufferedReader input = new BufferedReader(new FileReader(pathName));
//
//        try{
//            int cInt = input.read();
//            while(cInt != -1){
//                char key = (char) cInt;
//                if (frequency.containsKey(key)){
//                    long temp = frequency.get(key);
//                    frequency.put(key,temp+1);
//                }
//                else {
//                    frequency.put(key, (long) 1);
//                }
//
//                input.read();
//            }
//        }
//        catch(Exception e){
//            System.out.println("file empty");
//        }
//
//        finally{
//            input.close();
//        }
//
//        return Map.of();
//    }
//
//    @Override
//    public BinaryTree<CodeTreeElement> makeCodeTree(Map<Character, Long> frequencies) {
//        return null;
//    }
//
//    @Override
//    public Map<Character, String> computeCodes(BinaryTree<CodeTreeElement> codeTree) {
//        return Map.of();
//    }
//
//    @Override
//    public void compressFile(Map<Character, String> codeMap, String pathName, String compressedPathName) throws IOException {
//
//    }
//
//    @Override
//    public void decompressFile(String compressedPathName, String decompressedPathName, BinaryTree<CodeTreeElement> codeTree) throws IOException {
//
//    }
//}
