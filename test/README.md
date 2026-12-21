# Team Sesami Test Files
Nuggets 26F, Professor Kotz


## About
This file contains the test files we made to match each java class we wrote. 

## To Run
From inside '/server':


```bash
rm -rf out
javac -Xlint:all -d out -cp "$JUNIT" *.java ../test/GridTest.java
java -jar "$JUNIT" execute -cp out --select-class GridTest
```