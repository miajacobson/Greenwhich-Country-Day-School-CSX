/**
 * Short Assignment 2
 * Model attendees and graduates at a reunion.
 * @author Mia Jacobson, Dartmouth CS10, Winter 2026
 */

//base class
public class Attendee {
    String name;
    boolean rsvp;

    /**
     * Constructor
     * @param name name of attendee
     * @param rsvp boolean rsvp status of attendee
     */
    public Attendee(String name, boolean rsvp) {
        this.name = name;
        this.rsvp = rsvp;
    }

    //base class getters
    public String getName() {
        return name;
    }

    public boolean getRsvp() {
        return rsvp;
    }

    //base class setters
    public void setName(String name) {
        this.name = name;
    }

    public void setRsvp(boolean rsvp) {
        this.rsvp = rsvp;
    }

    /**
     * Convert name to a string representation.
     * @return String representation of the name of the attendee
     */
    public String toString() {
        String s = "Name: " + name;
        return s;
    }
}