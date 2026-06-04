/**
 * Problem Set 1- this is janes code (my origional code is in SA0 file)
 * Region growing algorithm: finds and holds regions in an image.
 * Each region is a list of contiguous points with colors similar to a target color.
 * @author Mia Jacobson, Dartmouth CS10, Winter 2026
 * @author Jane Rathbun, Dartmouth CS10, Winter 2026
 */

//imports for RegionFinder
import java.awt.*;
import java.awt.image.*;
import java.util.*;

public class RegionFinder {
    private static final int maxColorDiff = 20;              // how similar a pixel color must be to the target color, to belong to a region
    private static final int minRegion = 50;                // how many points in a region to be worth considering

    private BufferedImage image;                            // the image in which to find regions
    private BufferedImage recoloredImage;                   // the image with identified regions recolored

    private ArrayList<ArrayList<Point>> regions;            // a region is a list of points
    // so the identified regions are in a list of lists of points

    public RegionFinder() {
        this.image = null;
    }

    public RegionFinder(BufferedImage image) {
        this.image = image;
    }

    public void setImage(BufferedImage image) {
        this.image = image;
    }

    public BufferedImage getImage() {
        return image;
    }

    public BufferedImage getRecoloredImage() {
        return recoloredImage;
    }

    /**
     * Sets regions to the flood-fill regions in the image, similar enough to the trackColor.
     * // search neighboring pixels of the pixel you clicked
     * // compare the color of the region you clicked to the neighboring regions
     * // then it add together the pixel location of all similar colors to create a region
     * // process continues until no neighbor-of-neighbor-of... points are the desired color
     * // this region  is now recognized as the "paintbrush"
     */
    public void findRegions(Color targetColor) { //when you mouse click on an object to be your paintbrush, java only picks up that one pixel, so this function searches neighboring pixels to the pixel you clicked by comparing the color of the region you clicked to the neighboring regions. then it adds together the pixel location of all similar colors to create a region that is now recognized as the "paintbrush"
        // TODO: YOUR CODE HERE
        regions = new ArrayList<>();

        int width = image.getWidth();
        int height = image.getHeight();
        int radius = 1; //average r row above to r rows below, r cols left to r cols right

        BufferedImage visited = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);// give you a list of lists

        for (int x = 0; x < width; x++) {  //Loop over all the pixels
            for (int y = 0; y < height; y++) {


                if (visited.getRGB(x, y) == 0 && colorMatch(new Color(image.getRGB(x, y)), targetColor)) { //If a pixel is unvisited and of the correct color

                    ArrayList<Point> toVisit = new ArrayList<>(); // toVisit list to check neighbors
                    ArrayList<Point> subRegion = new ArrayList<>(); // Start a new region

                    visited.setRGB(x, y, 1);
                    toVisit.add(new Point(x, y));//append point to toVisit

                    while (!toVisit.isEmpty()) {//as long as there's some point in toVisit

                        Point p = toVisit.remove(toVisit.size() - 1);
                        subRegion.add(p);

                        for (int ny = Math.max(0, p.y - radius); ny < Math.min(image.getHeight(), p.y + 1 + radius); ny++) { //Loop over all its neighbors
                            for (int nx = Math.max(0, p.x - radius); nx < Math.min(image.getWidth(), p.x + 1 + radius); nx++) {
                                if (visited.getRGB(nx, ny) == 0 && colorMatch(new Color(image.getRGB(nx, ny)), targetColor)) { //If a pixel is unvisited and of the correct color

                                    visited.setRGB(nx, ny, 1);//change pixel to 1 to indicate "visited"
                                    toVisit.add(new Point(nx, ny));//add point to toVisit
                                }
                            }
                        }
                    }
                    if (subRegion.size() >= minRegion) {
                        regions.add(subRegion);

                    }

                }

            }
        }

    }


    /**
     * Tests whether the two colors are "similar enough" (your definition, subject to the maxColorDiff threshold, which you can vary).
     */
    protected static boolean colorMatch(Color c1, Color c2) {

        return (Math.abs(c1.getRed() - c2.getRed()) <= maxColorDiff
                && Math.abs(c1.getGreen() - c2.getGreen()) <= maxColorDiff
                && Math.abs(c1.getBlue() - c2.getBlue()) <= maxColorDiff); // returns if this statement true or false


    }

    /**
     * Returns the largest region detected (if any region has been detected)
     */
    public ArrayList<Point> largestRegion() {
        ArrayList<Point> largest = regions.get(0); //sets first region to largest

        for (ArrayList<Point> r : regions) {
            if (r.size() > largest.size()) {
                largest = r;
            }
        }
        return largest;
    }

    /**
     * Sets recoloredImage to be a copy of image,
     * but with each region a uniform random color,
     * so we can see where they are
     */
    public void recolorImage() {
        // First copy the original
        recoloredImage = new BufferedImage(image.getColorModel(), image.copyData(null), image.getColorModel().isAlphaPremultiplied(), null);
        // Now recolor the regions in it
        Color recolor = new Color(0, 0, 60); //blue will be the color of the recolor

        for (ArrayList<Point> r : regions) {
            for (Point p : r) {
                recoloredImage.setRGB(p.x, p.y, recolor.getRGB());

            }

        }


    }
}
