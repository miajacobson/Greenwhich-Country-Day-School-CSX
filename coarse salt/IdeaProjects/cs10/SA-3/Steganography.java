/**
 * Short Assignment 3
 * Encode a text message into an image, then decode the message from the image.
 * @author Mia Jacobson, Dartmouth CS10, Winter 2026
 */

import java.awt.*;
import java.awt.image.BufferedImage;

public class Steganography {

    private Character STOP_CHARACTER = '*'; //this character indicates the end of the message
    private int BITS_PER_CHARACTER = 7; //each character in a message is this many bits long
    private int MAX_COLOR = 255; //max pixel red, green, or blue color value

    /**
     * Hides a message in an image.  First add a stop character to the end of the message so when a message is recovered
     * the recovery operations knows it is at the end of the message when it encounters the stop character.
     * Convert each character in message to "1" and "0" bit.
     * For each bit, alter the red component so that "0" bits result in an even red color, while "1" bits result in an odd
     * red color.  Use Integer.toBinaryString(c) to create a String of "1" and "0" bits from Character c.
     * @param original - BufferedImage holding the image to hide the message in
     * @param message - String message to hide
     * @return - altered BufferedImage result where pixels are even if bit is "0" and odd if bit is "1"
     */

    public BufferedImage hideMessage(BufferedImage original, String message) {
        int x = 0, y = 0;
        message += STOP_CHARACTER;
        BufferedImage result = new BufferedImage(original.getColorModel(), original.copyData(null), original.getColorModel().isAlphaPremultiplied(), null); //make copy of original image so we don't alter the original image

        //Print an error message if there are not enough pixels in the image to store the entire message and return null
        if ((original.getHeight() * original.getWidth()) < BITS_PER_CHARACTER * message.length()){
            System.out.println("invalid. please choose a shorter message.");
            return result;
        }

        for (int i = 0; i < message.length(); i++) { //Loop over each character c in the message
            char c = message.charAt(i);
            String bits = Integer.toBinaryString(c); // Convert c to binary using: String bits = Integer.toBinaryString(c); should be 7 "0" or "1" bits
            if (bits.length() < 7) { //Java quirkiness: if bits length is 6, prepend with a "0" character (e.g., bits = "0" + bits)
                bits = "0" + bits;
            }

            for (int j = 0; j < bits.length(); j++){//Loop over each bit character in bits String{
                Color color = new Color(original.getRGB(x,y));
                if (bits.charAt(j) == '0' && color.getRed() % 2 == 1) {//If bit == '0' and red component of the pixel at x,y is odd
                    int red = color.getRed() + 1;//Increment the red component by 1 to make it even
                    if (red > 255) { //handle overflowing max color of 255 by setting it to 254
                        red = 254;
                    }
                    Color newRed = new Color(red, color.getBlue(), color.getGreen());//Keep the existing green and blue components unchanged by passing in blank color.getBlue() and color.getGreen()
                    result.setRGB(x, y, newRed.getRGB());
                }
                else if (bits.charAt(j) == '1' && color.getRed() % 2 == 0) { //Else if bit == '1' and red component of the pixel at x,y is even
                    int red = color.getRed() + 1; //Increment the red component by 1 to make it odd
                    Color newRed = new Color(red, color.getBlue(), color.getGreen()); // Keep the existing green and blue components unchanged
                    result.setRGB(x, y, newRed.getRGB());
                }

                x+=1;  //if x > image width set x to zero to start next row
                if (x == original.getWidth()){ //If x goes beyond image width, begin at the start of the next row of pixels
                    x=0;
                    y+=1;
                    return result;
                }
            }
        }
        return result;
    }

    /**
     * Recover message hidden in image.  Loop until stop character is encountered.
     * @param img - BufferedImage with hidden message
     * @return String with recovered message
     */

    public String getMessage(BufferedImage img) {
        String message = "";//Set message = ""
        String temp = ""; //Set temp = ""
        int x = 0, y = 0;//Set integers x and y to 0


        for (int i = 0; i <img.getWidth()*img.getHeight(); i++) { //Loop over each character c in the message
            Color color = new Color(img.getRGB(x, y)); //Read the red color component at image location (x, y)


            if (color.getRed() % 2 == 0) { //If the red color is even, add a '0' character to temp
                temp = temp + "0";
            } else if (color.getRed() % 2 == 1) { // If the red color is odd, add a '1' character to temp
                temp = temp + "1";
            }

            if (temp.length() == BITS_PER_CHARACTER) { //Every seven pixels, convert String temp to a character
                char lastCharacter = (char) Integer.parseInt(temp, 2);

                if (lastCharacter == '*') { //Loop until encountering stop character ‘*’
                    break;
                } else  {
                    message = message + lastCharacter;
                }

                temp = ""; //Reset temp to an empty String

            }
            if (x >= img.getWidth()-1) { //Move to the next pixel (stay on the image!)
                x = 0; //If x goes beyond image width, begin at the start of the next row of pixels
                y += 1;
            }
            else {
                x += 1;
            }

        }
        return message; //return message
    }



    public static void main(String[] args) {
        String originalImageFileName = "pictures/baker.png";
        String hiddenImageFileName = "pictures/hidden.png"; //do not use lossy jpg format, corrupts message, use png
        String message = "Great job on this problem!  Good luck with the rest of the term. Now to make the message really crazy long so the message will have to go beyond a single line of pixels in the image.  This should be about enough. If the picture is only 800 pixels wide, about 115 characters would do the trick";

        //hide message in image
        System.out.println("Hiding message: " + message);
        BufferedImage image = ImageIOLibrary.loadImage(originalImageFileName);
        Steganography s = new Steganography();
        BufferedImage hiddenMessageImage = s.hideMessage(image, message);
        ImageGUI gui = new ImageGUI("SA-3  Can you tell the difference between images?",image, hiddenMessageImage);

        //save image with hidden message to disk
        ImageIOLibrary.saveImage(hiddenMessageImage, hiddenImageFileName,"png");

        //read image from disk and retrieve message from image
        BufferedImage img = ImageIOLibrary.loadImage(hiddenImageFileName);
        String recoveredMessage = s.getMessage(hiddenMessageImage);
        System.out.println("Recovered message: " + recoveredMessage);

    }
}

