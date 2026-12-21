# Team Sesami

## Authors

"We take full responsibility for all the code and other materials submitted as part of this assignment. We did not use any AI-coding tools in completing this lab."

* Mia Jacobson
* Sarah Parigela
* Sean Mutunhire

## About Nuggets

This repository contains Team Sesami's code for the CS50 "Nuggets" game, in which players explore a set of rooms and passageways in search of gold nuggets.
The rooms and passages are defined by a *map* loaded by the server at the start of the game.
The gold nuggets are randomly distributed in *piles* within the rooms.
Up to 26 players, and any number of spectators, may join a given game.
Each player is randomly dropped into a room when joining the game.
Players move about, collecting nuggets when they move onto a pile.
When all gold nuggets are collected, the game ends and a summary is printed. 

## To Run

Server: java -cp out Server ../maps/MAP.txt 2>server.log

Client: /client localhost PORT NAME 2>/tmp/client.log


## Materials

To run our Nuggets solution, you need lanterna-3.1.5.jar -- copy it from the examples directory, or download it from [Maven Central](https://central.sonatype.com/artifact/com.googlecode.lanterna/lanterna/3.1.5).

* `DESIGN.md` - Sesami Design Spec
* `IMPLEMENTATION.md` - Sesami Implementation Spec
* `Messenger.java` - support class (given)
* `Log.java` - support class (given)
* `maps/` - some sample maps, including Sesami's homeade map: 'sesami.txt'
* `images/` - images of our UML diagrams
* `test/` - test files for each java class, and a bash file 'runtests.sh'
* `server/` - each of our java classes for the core functioning of Nuggets
    * `docs/` - html files for javadoc website


## Extra credit

We implemented all 3 Extra Credit options:

1.  Server accepts optional server arguments to override default game parameters, e.g.: --gold 500 --minpiles 15 --maxpiles 40 --seed 123 (note the last one replaces the optional positional argument in the current spec). This is compled both in Grid.java and in Server.java.

2. Server validates the map read from a file, ensuring it meets all specifications of a "valid map". This is implemented by ValidateMap.java, whose isValid() function is called in main when a map is read in.

3. When one player moves onto the space occupied by another player, each player may 'pickpocket' the other - that is, each player obtains a random subset of the other player's purse. This is completed in Game.java.



