# Backtracking method
My backtracking method, solve,) takes in a List of words, an index, and a instance of Grid. First, the method checks if the index (position in the list of words) is equal to the size of the word; indicating that all checks have passed on all the letters, and returns true. Next, there is a nested for loop. The outer one loops through the height, or rows of the grid, and the inner one loops through the width, or the columns of the grid (these two for loops cover each dot in the grid. Then, within an if statement, canPlace is called on each word. If this is true, a new instance of Placement is instantiated (placement), and the word is placed the grid. That placement, which holds a recieipt of the placement, is then returned for use if the word needs to be removed later. Then, if the recursive call returns true, solve returns true. If it returns false, the word is removed and the nested loops try the next spot. False is returned if every row, column, and direction has been tried for that word. solve is called recursivley; if each word in the List makes it to this point, true is returned. Otherwise, the instance of Placement (placement) is removed (the backtracking). False is returned.

p.s.
Additionally, in the spec it mentioned having a fooTest.java for every foo.java. However, for my main (Crossword.java), I have included tests in my bash script (tests.sh) instead. 

## UML diagram

![UML diagram of the crossword program](UML.png)
