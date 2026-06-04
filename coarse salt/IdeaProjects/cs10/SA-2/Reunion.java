public class Reunion {
    int maxAttendee;//instance variable for maximum number of attendees
    Attendee[] attendees;//creates an open array called attendees. used to store attendees as objects

    /**
     * Constructor
     * @param maxAttendee sets the limit for how many attendees can come to the reunion
     */
        public Reunion(int maxAttendee) {
        this.maxAttendee = maxAttendee;
        this.attendees = new Attendee[maxAttendee];//instantiating array
    }

    /**
     * appends attendees to the guest list
     */
    public void addAttendee(Attendee x) {
        boolean isAdded = false;
        for (int i = 0; i < maxAttendee; i++) {
            if (attendees[i] == null) {
                attendees[i] = x;
                isAdded = true;
                System.out.println("Added " + x.getName() + " rsvp: " + x.getRsvp());
                break;
            }
        }
        if (isAdded == false) {
            System.out.println("Sorry, no more attendees can be added to the guest list");
        }
    }
    /**
     * go through our array, using an if statement checking if the name we were given is equal to the name of the object in that index
     * if it is, switch the rsvp,  if we don't find them, print a message
     */
    public void updateRsvp(String name, boolean rsvp) {
        // if it is, switch the rsvp
        // if we don't find them, print a message
        boolean updated = false;
        for (int i = 0; i < maxAttendee; i++) {
            if (attendees[i].getName().equals(name)) {//use .equals to compare objects(?)
                attendees[i].setRsvp(true);
                updated = true;
                System.out.println("updated attendee information " + " name" + name + " rsvp" + rsvp);

            }
        }
        if (!updated) { // check if we didn't update
            System.out.println(name + " not found");
        }
    }
    /**
     * 1st for loop: find attendees who have rsvp  and convert their name (and grad year/department if applicable) to a string
     * 1st for loop: find attendees who have not rsvp and convert their name (and grad year/department if applicable) to a string* @return String representation of name (and grad year/department if applicable)
     */
    public String toString() {
        String s = "";

        s += ("Reunion attendees that have RSVP: \n");
        for (int i = 0; i < maxAttendee; i++) {
            if (attendees[i] == null)
                break;
            if (attendees[i].getRsvp()) {
                Attendee x = attendees[i];
                s += x.toString() + "\n";
            }
                }

        s += ("Reunion attendees that have NOT RSVP: \n");
        for (int i = 0; i < maxAttendee; i++) {
            if (attendees[i] == null)
                break;
            if (attendees[i].getRsvp() == false) {
                Attendee x = attendees[i];
                s += x.toString() + "\n";

            }
        }
        return s;
    }

    public static void main(String[] args) {
        Reunion r = new Reunion(5);
        r.addAttendee(new Attendee("Alice", true));
        r.addAttendee(new Attendee("Bob", false));
        r.addAttendee(new Graduate("Charlie", true, "22", "Government"));
        r.addAttendee(new Graduate("Denise", false, "21", "Econ"));
        r.addAttendee(new Graduate("Elvis", true, "23", "Computer Science"));
        r.addAttendee(new Graduate("Falcon", false, "26", "Biology"));
        System.out.println(r);
        System.out.println();

        System.out.println("Update rsvp status");
        r.updateRsvp("George", false);  //print not found
        r.updateRsvp("Bob", true);  //update
        System.out.println(r);
    }
}

