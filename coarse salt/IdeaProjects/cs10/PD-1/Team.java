//*Create a class called "Team"
public class Team {
    //*Define private instance variables to hold the team's mascot name and the team's current score
    private String mascotName;
    private int currentScore;

    //*Define a public constructor that takes one parameter and uses its value to initialize the mascot name, while initializing the score to 0
    public Team(String mascotName) {
        this.mascotName = mascotName;
        this.currentScore = 0;
    }

    //*Define public "getters" for the two instance variables
    public String getMascotName() {
        return mascotName;
    }

    public int getCurrentScore() {
        return currentScore;
    }

    //*Define a public method "score" that adds two points to the team's score
    public void score() {
        currentScore += 2;
    }

    //*main method (creates two teams, has the first team score once, has the second team score twice, prints the name of the mascot of the team who has more points
    public static void main(String[] args) {
    Team dartmouth = new Team("big green"); //creates team 1
    Team harvard = new Team ("crimson"); //creates team 2

    //*first team scores once
    dartmouth.score();
    //second team scores twice
    harvard.score();
    harvard.score();

    //prints the name of the mascot of the team who has more points using an if-statement
    if (dartmouth.getCurrentScore() > harvard.getCurrentScore()){
        System.out.println(dartmouth.getMascotName() + " has won!");
    }
    else if (dartmouth.getCurrentScore() < harvard.getCurrentScore()){
        System.out.println(harvard.getMascotName() + " has won!");
    }
    else{
        System.out.println("Tie!");
    }

    }

}


