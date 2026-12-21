# CS50 Nuggets
## Implementation Spec
### Sesami, Fall 2026

According to the Requirements Spec, the Nuggets game requires two standalone programs: a client and a server. Since we are a team of 3, we are only implementing server. Our server design includes main (server), player, point, game, and grid modules. We describe each module separately. We do not describe the support classes or packages provided for us. We avoid repeating information that is provided in the requirements spec.

## Server

Our Server consists of the following classes:

-Server.java\
-Player.java\
-Point.java\
-Game.java\
-Grid.java

## How to view our classes and methods
Please see the subdirectory `docs` within the `server` folder containing Javadocs for all classes used by our Server. Open `index.html`.

---

## Plan for division of labor

-_Mia_: Player.java, Grid.java\
-_Sarah_: Point.java, Game.java\
-_Sean_: Server.java

Since we are trying to "design to test”, we thought it would make the most sense for each person to document and write JUnit tests for the modules they write. In terms of integration and system testing, we will collaboratively come together and test as a team.


---

## Data Structures

CONSTANTS

Grid: 
ROOM_SPOT ‘.’
PASSAGE_SPOT ‘#’
HORIZONTAL_WALL ‘-’
VERTICAL_WALL ‘|’
CORNER ‘+’
ROCK ‘ ‘
GOLD_TOTAL 250
GOLD_MIN_PILES 10
GOLD_MAX_PILES 30

Game:
 MAX_NAME_LENGTH 50
MAX_PLAYERS 26
GOLD_SYMBOL ‘*’
SELF_SYMBOL ‘@’

Server: 
QUIT_KEY ‘Q’



| Class  | Member               | Java type                          | What it holds                                                      |  
|--------|----------------------|------------------------------------|--------------------------------------------------------------------|
| Point  | row, col             | int, private final                 | Position; row 0 is the top.                                        |   
| Point  | symbol               | char, private final                | The base-map character at this gridpoint.                          |  
| Player | letter               | char, private final                | Identity on every display; never reused.                           |   
| Player | name                 | String, private final              | The cleaned name, used in the summary.                             |   
| Player | address              | InetSocketAddress, private final   | Where to send this player's messages.                              |   
| Player | purse                | int                                | Nuggets collected.                                                 |   
| Player | active               | boolean                            | False after the player quits.                                      |   
| Player | position             | Point                              | Where the player stands.                                           |   
| Player | known                | HashSet<Point>                     | Every gridpoint ever seen. Only grows.                             |   
| Player | visible              | HashSet<Point>                     | Gridpoints in view now. Replaced on each step.                     |   
| Grid   | map                  | Point[][], indexed [row][col]      | The base map, built once.                                          |   
| Grid   | numRows, numCols     | int                                | Grid size.                                                         |   
| Grid   | roomSpotsList        | List<Point>                        | Every room spot.                                                   |   
| Grid   | goldMap              | Map<Point, Integer>                | Pile location to nuggets; an entry is removed when collected.      |   
| Grid   | goldRemaining        | int                                | Nuggets not yet collected.                                         |   
| Game   | grid                 | Grid, private final                | The board.                                                         |  
| Game   | rng                  | Random, private final              | The seeded generator, so a seed repeats a game.                    |   
| Game   | players              | Player[26]                         | Slot i holds the player whose letter is A plus i. Never compacted. |   
| Game   | playerCount          | int                                | Slots used; the next letter to hand out.                           |   
| Game   | playersByAddress     | HashMap<InetSocketAddress, Player> | Finds the sender of a message. Quitters stay in it.                |   
| Game   | spectators           | LinkedHashSet<InetSocketAddress>   | Current spectators.                                                |  
| Server | game, messenger, log | Game, Messenger, Log               | The server's only state.                                           | 



---


## Security and Privacy properties

No Authentication

-UDP gives us only the sender’s address, and the server teats that address as the clients identity. Anyone who can send a datagram to the port can join and anyone who learns the players address and port could send keystrokes as that player. The requirements spec asks for nothing more, so this is a limitation.

The server trusts nothing from clients.

-The client would receive its own display which is the remembered map as well as what is in view now. Other players’ known sets and the sizes of the gold piles are never sent. A player learns a pile’s size only when the gold is collected. Spectator gets the full view

Names are cleaned up

-Game.cleanName would truncate the name to 50 characters and replace anything that isn’t printable with an underscore. Names would appear in the final summary of the client termina

Limits

-26 is the max number of players. Spectators would be unlimited because the spec says any number, so a lot of SPECTATE messages would use up a lot of memory, so this would be a limitation

Privacy

-The server keeps only a player’s cleaned name and network address in memory and then discards them on exit. The log can contain names, addresses, and message text so logs files shouldn’t be posted publicly

---
## Error Recovery

The server shouldn’t crash with bad input. It would check the inputs explicitly and then answer problems with a message. Checked exceptions are caught in main, which prints a message to stderr and exits non-zero. Unchecked exceptions are programmer mistakes, so we do not hide them, they should show some stack trace during testing as in Prof. Kotz’s demos. 

Some examples of what the situation would be and how the server would respond:
If the number of arguments is wrong, or the seed is not a positive integer, the server prints a usage message to stderr and exits non-zero.

If the map file is missing or unreadable, the server prints an error message to stderr and exits non-zero.

If the map has too few room spots for the gold, the server prints an error message to stderr and exits non-zero.

If the socket cannot open, or a fatal error happens while receiving, the server logs it and shuts down cleanly.

If an unknown message type arrives, the server logs it and replies ERROR.

If a KEY message’s text is not exactly one character, the server replies ERROR.

If an unknown keystroke arrives from a player or a spectator, the server replies “ERROR unknown keystroke” and the game state does not change.

If a KEY arrives from an unknown address, or from a player who has quit, the server logs it and ignores it.

If a second PLAY or SPECTATE arrives from the same address, the server replies “ERROR already joined”.

If a 27th player tries to join, or a player’s name is empty, the server replies QUIT with the exact text from the Requirements Spec.

If a move goes into a wall or rock, the player stays put and no update is sent.

If a send fails, the server logs it and carries on. The next display repairs the client’s view.

If a UDP message is lost or reordered, the next DISPLAY corrects it, because every DISPLAY is a complete picture. A lost join or quit message is not recovered.

If a client disappears without quitting, the player stays in the game, because UDP has no disconnect signal.

If the server itself crashes, the game is lost, because there is no saved state.


---

## Resource Management

Network socket + log:
One messenger and one log for the whole run
Every send goes through one method, so there is one place to check each

Closing: 
Server implements AutoCloseable, like the demo server, and close() would close the messenger. Main closes the server and log before it exits

Files: 
The map file is read once into memory, Files.readAllLines opens and closes it.

Threads
None beyond the main thread. All state is touched by the one thread so there are no other locks to manage

Memory:
In an example, a map could have 1,700 Point objects. Each player’s sets hold references to those same objects, so 26 players add at most 44,000 references. Display strings would be built fresh and then discarded

CPU:
Going with the same example from above, visibleFrom would check about 1,700 lines per step which should be fast enough that we don’t need to optimize

Logging load:
Messenger logs the full text of every message. If we were to have many bots, each move would cause up to 26 GOLD and 26 DISPLAY messages of a byte for every object so 1,700 bytes each. During bot tests we send stderr to a file and not to the terminal

---

## Persistent Storage

None. the map file is read-only input, and the server writes no files. The Game state lives only in memory and will end with the program. The scoreboard goes to stdout and the logs go to stderr, which the user can redirect to a file as desired.

---

## Testing plan

### unit testing

How we test each unit before integrating it with the main program:

-We will write JUnit tests for each class, to confirm that its methods individually and the class as a whole behave as intended

-We will test as we go and make sure each block of code compiles, using javac -Xlint:all with no warnings

-We want to design to test, each person would document and write the JUnit tests for the classes they write. Integration and system testing would be done collaboratively as a team

-We run the tests under several conditions on the map… tiny hand-made map with one small room, so results can be checked by hand; the example map from the Requirements Spec, which has passages that bend and fork and a non-convex room; a larger map from the maps directory; and a map whose lines have different lengths, to check the padding

-The requirements spec lets us assume a map is valid, so we only check that the file can be opened, but we also run checkmap on every map we use


### integration testing

-We combine the classes two at a time and write a small junit test for each pair before moving on; player with point, player with grid, and grid with game

-Only then do we add the server and run the whole program

-We write a bash script that runs the server with good and bad command lines (no arguments, a missing map, a bad seed) and checks the exit status and messages

-We use the provided democlient to send malformed messages to the server; and unknown message type, a KEY with the wrong length, a 27th PLAY, an empty name, a key from an unknown address, and a duplicate PLAY. none of these may crash the server

-We run every map through checkmap before using it, and use a seed so a failing game can be repeated.


### system testing

-Although we are not writing a client program, we will use Professor Kotz’s Client program to make sure our server performs as intended. A player joins and sees the map, moves and sprints, picks up gold, swaps with another player, and quits. A spectator sees everything. Several clients and bots play at once. A game ends with a correct summary on every client.

---

## Limitations

-UDP messages can be lost or reordered and the server doesn’t retry. The next display repairs a lost update but a lost QUIT connection or join isn’t recovered

-A client that disconnects without quitting stays in the game

-There is no authentication and the number of spectators is unlimited

-Every move builds and sends a full display to every client

-If every player quits while gold remains, the server keeps waiting until the gold is collected or someone stops it
