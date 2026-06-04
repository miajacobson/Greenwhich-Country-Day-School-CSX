    //subclass Graduate
    public class Graduate extends Attendee {
        String gradYear;
        String department;

        /**
         * Constructor
         * @param name name of attendee
         * @param rsvp boolean rsvp status of attendee
         * @param gradYear graduation year of graduate
         * @param department department of study of graduate
         */
            public Graduate(String name, boolean rsvp, String gradYear, String department) {
            super(name, rsvp);//calls name and rsvp from base class
            this.gradYear = gradYear;
            this.department = department;

        }
        //subclass getters
        public String getGradYear() {
            return gradYear;}
        public String getDepartment() {
            return department; }

        //subclass setters
        public void setGradYear(String gradYear) {
            this.gradYear = gradYear; }
        public void setDepartment(String department) {
            this.department = department;}

        /**
         * Convert grad year and department to a string representation.
         * @return String representation of the grad year and department of the graduate
         */
        public String toString(){
            String s = super.toString() + "\n";
            s += "\tgrad year: " + gradYear + "\n";
            s += "\tdepartment: " + department + "\n";
            return s;
        }
    }

