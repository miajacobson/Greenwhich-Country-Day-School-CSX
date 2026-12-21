# CS50 Nuggets
## Design Spec

### Sesami, Fall, 2026

### Team name, term, year

> This **template** includes some gray text meant to explain how to use the template; delete all of them in your document!

The Nuggets game requires two standalone programs: a client and a server.
Our client design includes one main class and NN support classes.
Our server design includes one main class and NN support classes.
We describe each program and class separately.
We do not describe the support classes and we avoid repeating information that is provided in the Requirements Spec.

> edit the above paragraph to suit your design.
The Nuggets game requires two standalone programs: a client and a server. Our client design includes one main class (Client) and three support classes (PlayerClient, SpectatorClient,
ClientDisplay). Our server design includes one main class (Server) and four support classes (Game, Grid, Player, Point). We describe each program and class separately. We do not describe the support library, and we avoid repeating information that is provided in the [Requirements Spec](REQUIREMENTS.md); see it for the game rules, the network protocol, and the definition of visibility.

## Client

### Major design decisions

Spectator and player both implement client class. We made them subclasses of one client class instead of making separate classes because the info and behavior is repeated. Parsing the elements and talking to the server and handling grid, display, quitting, drawing any errors, making the screen. The only difference is that the message shown on screen would be different for spectator and player. We also chose to include a client display class

 1. *spectator*, the passive spectator mode described in the Requirements Spec.
 2. *player*, the interactive game-playing mode described in the Requirements Spec.
A server manages the game The game logic is not held by the client. There is no validation of keystrokes or tracking gold on the map or computing visibility. The keystrokes are all sent to the server and whatever the display string is sent back is what is drawn by the server display. Grid will be responsible for exact locations: The amount of gold allocation will also be tracked here

There will be concurrent activities for both keyboard input and network input.

### User interface

See requirements spec for both the command-line and interactive UI.

### Inputs and outputs

Input:
Keystrokes from keyboard
Messages from server

Output:

server to player/spectator messages (following rules such as providing a name, “thanks for playing” when player quits)
Screen display
Maybe some sort of log of inbound and outbound messages

### Functional decomposition into modules (classes)

- main (Client.java) implements client interface
  - serverAddress
  - int remainingGold
  - string notes //notes that would be put on the screen?

  - createClientDisplay() // initiates new screen for client to see
  - connectToNetwork(); // handle first argument, joins the game
  - parseArgs(); //checks how many args valid/determine if player or spectator based on if name (second arg) is provided or not
  - join() // abstract
  - statusLine() //also abstract, role as a client (player or spectator)
  - pickUpGold(what args???)
  
Summary of main: main (Client) implements the client interface, as described in the Requirements Spec. Responsibilities: parseArgs() (checks that the number of arguments is valid, and decides player or spectator by whether a player name is provided), and connectToNetwork() (handles the hostname and port arguments, and joins the game). The player name is held by the player subclass. Still need to figure out: we will need some loops for network and also some handler functions probably for quitting, display, grid, gold, error handling, message, etc.


- subclass player extends client
  - variables:
    - String Name
    - Char Letter (A, B, C, etc.)
    - Int goldAmount
  - pickUpGold(); //updates goldAmount when the server reports that gold has been collected
  - join()
  - String statusLine()

- subclass spectator extends client
  - Joins with no name and shows a spectator status line on screen
  - join()
  - String statusLine()

- client interface
  - as described on requirements spec

- Client display:
  - Int rows
  - Int col
  - validateSize();
  - closeDisplay()
  - update(status, text)
  - the terminal screen: draws the status line and grid, checks the window size, and shows brief notes

#### UML50 diagram

![UML diagram of Client Program](images/clientUML.png)

### Pseudo code

> Write pseudocode for `main()` here.
> See the Server section for a formatting example.

```
main();
parseArgs():
	if the number of arguments is not 2 or 3: print usage to stderr, exit non-zero
	hostname = argument 1; port = argument 2 (an integer in the allowed port range)
	if argument 3 exists: mode = player, name = argument 3
	else: mode = spectator
if mode is player: client = new PlayerClient(name)
else: client = new SpectatorClient()
open the log (stderr)..?
initialize the display
connectToNetwork()
	resolve hostname and port to the server's address; on failure print error, exit non-zero
	initialize the messaging module
	join()
start the input activity: inputLoop()
run the network activity: networkLoop()
(handleQuit closes the display, prints the explanation, and exits)
```

---

## Server

### Major design decisions

**Game and grid as separate classes**

- Discarded idea of game and grid in one class
- Grid as its own class would focus on just reading the map and having view of what is on it
- Game will keep track of everything on the grid that changes such as where each player is, where each pile of gold is.
- This will keep the map code small and testable in smaller pieces
- Allows us to change how the grid is stored without affecting game rules

**Visibility will live in grid**

- Only depends on base map, not affected by the things or people in the map
- Should get its own unit tests

**The server will handle one message at at a time**

**The player slots are fixed and never reused.** The players will have one of 26 slots that are indexed by letter. Someone who quits will stay in that slot inactive, guaranteeing that a letter is never reused.

**Displays will be built on demand**

- Each player has a known set of gridpoints that they have ever seen
- A players display is assembled front eh base map and the players known and visible sets, and the gold and other players positions
- Display string can't tell you how much gold is in a pile

### User interface

See requirements spec for the command-line interface.
There is no interaction with the user.

### Inputs and outputs

inputs:

- map file
- messages from clients

Outputs:

- error messages to stderr
- messages to client (beginning, during, and after game)
- scoreboard: the game over summary to stdout, port number at startup
- log of the inbound and outbound messages

### Functional decomposition into modules (classes)

> Describe how your server is decomposed into modules (classes), and how they relate, at a high level.
> Draw their relationship in UML50 below, and describe each module in its own level-2 section below.

**SERVER.JAVA (MAIN CLASS)**

- Game  = new game
  - monitoring rules of game
  - track keystrokes
  - allowing players to swap places
- monitorGoldLevel(); // Monitor the number of gold nuggets remaining; when it reaches zero, the server shall prepare a tabular summary (below), send a QUIT message (to all clients) with that summary, print the summary, and exit. (trackGold() initialized to goal total)
- notifyClients() // Update all clients whenever any player moves or gold is collected.
- gameover()
- various “send” methods? Again need to figure out how the server exactly sends information
- readArgs //parses arguments from the command line (this goes in game)
  - parse(); // distinguishes command line args

**GAME CLASS**

- MaxNameLength = 50;
- MaxPlayers = 26;
- GoldTotal = 250;
- GoldMinNumPiles = 10;
- GoldMaxNumPiles = 30;
- startNetwork(); // Initialize the network and announce the port number.
- acceptPlayers() // Accept up to MaxPlayers players; if a player exits or quits the game, it can neither rejoin nor be replaced. Thus: once a player has quit, its letter is never re-used.
- readArgs() would parse and validate command line
- quitPlayer
- move(player, row, column, bool sprint)
- addSpectator()
- summary() string
- playerAt(point)
- goldAt(point)
- int goldRemaining()

**GRID CLASS**

- Grid (read map, keep track on what is/isn't on grid)
  - cells ; `char[rows][cols]`
  - rows()
  - cols()
  - Char at(row, col) //for a given point, what exists there? (.,#,-,..?)
  - isVisible(from, to); bool
  - visibleFrom(point); set of Point objects
  - bool in bounds
  - bool iswall
  - bool is room
- placeGold();
- Initialize the game by dropping at least GoldMinNumPiles and at most GoldMaxNumPiles gold piles on random room spots; each pile shall have a random number of nuggets. (The total number of nuggets should equal GoldTotal.)
- series of getters for things that exist on the grid (location of players, lotion of gold, checking validity of map (are there walls))
- readMap (inside of grid)
  - read(); // reads map

**PLAYER CLASS**

one players letter ,name gold amount position address active flag (at sign) known and visible sets

- Known set of point objects
- Visible set of point objects

//visible + known = what parts of map player can see at any given time

- addGold()
- moveTo()
- see(points)
- quit()

**POINT CLASS– this would be a row column pair used by all of the above**

- Int row
- Int col
- object containing row, col
- keep list of objects for what part of map they can see
- Lists are made up on point objects, lists exist in player class

#### UML50 diagram

![UML diagram of Server Program](images/serverUML.png)

### Pseudo code

```
Game  = new game
trackGold = goldTotal

notifyClients();
Message.send //from provided message class
gameOver();
	If gold level == 0;
		print scoreboard
		notifyClients(“quit message”)
		System.exit(0)


parseArgs();
throws IOException
if (args.length ==1){
       args[0] = portname
   }

if (args.length ==1){
       args[0] = portname
       args[1] = playerName
   }
```

---

## Module Client

main (Client) implements the client interface, as described in the Requirements Spec. Responsibilities: parseArgs() (checks that the number of arguments is valid, and decides player or spectator by whether a player name is provided), and connectToNetwork() (handles the hostname and port arguments, and joins the game). The player name is held by the player subclass. Still need to figure out: we will need some loops for the network and also some handler functions probably for quitting, display, grid, gold, error handling, message, etc.


Abstract base class

Main program of client

Parses arguments and connects to the server and sends keystrokes and handles inbound messages, tells clientdisplay what to draw

### Major methods

#### parseArgs

Checks the arguments count and decides the mode (player or spectator)

#### connectToNetwork

Resolves the firs two arguments to the servers address and initializes messaging

```
Resolve hostname and port to an address; on failure print error, exit nonzero
Initialise messaging module
join()
```

#### inputLoop

Reads the keystrokes nad sends to sever

```
While key is real and can be read
	Clear the note out
	sendKey(key)
On the end of input;
	sendKey(“key”)
```

#### networkLoop

Receives messages until told to quit

```
Loop:
	Message = receive()
	If message is null then break
	Handle the message (message)
```

#### handleMessage

I think we need some sort of handler for message not 100% sure how this would work, like a way to manage the words that are being sent in

#### More handlers?

- Handle grid
- Handle gold
- Handle display
- Handle quit
- Handle error

### Major data structures

- Server address
- Gold remaining and the current note
- Most recent grid text so the screen can be redrawn -

---

## Module PlayerClient

Player mode, extends client. Hold the player name and letter and gold amount

### Major methods

#### Join

Send “PLAY name” to the server

#### pickUpGold

Runs when the server reports that gold has been collected

Updates goldAmount and sets a note that shows that gold has been updates

```
goldAmount = p
If n>0: note = “gold receive:n” or smth idk man
```

#### statusLine

```
Return “player <letter> has <gold amount> nuggets(<remaining> nuggets unclaimed)”
With a note if needed
```

### Major data structures

- Player name, assigned letters, gold amount

---

## Module SpectatorClient

Spectator mode. Extends the client. It has no letter or gold of its own

### Major methods

#### join()

Send “SPECTATE” to the server

#### statusLine

```
Return “spectator: <remaining> nuggets unclaimed”
And a note if needed
```

---

## Module ClientDisplay

This would own the terminal screen, can only draw one thing at a time, so any method that changes the screen must be mutually exclusive with the others

### Major methods

#### validateSize

```
If the window has fewer than (some number of rows) or fewer than some number of columns
Or greater as well
	Show a message giving required size
	Return false
Return true
```

#### Update

Status text

### Major data structures

- Screen handling
- Grid dimensions

---

## Module Server

Main class of the server

Should run the receive loop and dispatch the message to a handler, send outbound messages

### Major methods

#### readArgs

Parses command line and differentiates between map path and the optional randomness seed

#### startNetwork

Initialize the messaging module and announce the port number on stdout

#### Message handler??

#### acceptPlayers

Admits players and spectators

```
if from is already a player or spectator: sendError(from, "already joined"); return
if message is SPECTATE:
    game.addSpectator(from)
    sendGrid(from)
    sendGold(from, 0, 0, game.goldRemaining)
    sendDisplay(from, game.spectatorDisplay())
    return
// message is PLAY
if game is full (MaxPlayers):
    sendQuit(from, "Game is full: no more players can join."); return
name = rest of message after "PLAY "
if name is empty after trimming spaces:
    sendQuit(from, "Sorry - you must provide player's name."); return
Shorten name to MaxNameLength
replace each character that is not graphic, space, or tab with "_"
player = game.addPlayer(name, from)
SEND MESSAGES FROM SERVER TO CLIENT? below
sendOk(from, player.letter)
sendGrid(from)
sendGold(from, 0, 0, game.goldRemaining)
sendDisplay(from, game.displayFor(player))
send an updated display to every other client (the new player may be visible)
```

#### playGame

Should handle the key press, for keystrokes, and also quitting, moving, sprinting, swapping places with other players, etc.

```
key = the single character after "KEY "
if from is a spectator:
    if key is 'Q': sendQuit(from, "Thanks for watching!"); game.removeSpectator(from)
    else: sendError(from, "unknown keystroke")
Else if from and active player
    If key is Q
        Quit player
        Send quit
        Notify clients
    Else if key is one of the ones that we have allowed key strokes or also the capital version
        Direction
        Sprint for capital
        Game move
        If monitorGoldLEvel says no gold left
            Return
    Else send error (unknown keystroke)
```

#### notifyClients

Tells every client about a change

```
For each active player p
    Send gold
    Send display
For each spectator s
    Send gold
    Send display
```

#### monitorGoldLevel

```
Return game gold remaining == 0
boolean
```

#### gameOver

```
Text “game over” + games summary ()
Send QUIT to every active player and spectator
Print text to stdout
```

### Major data structures

- Game object

---

## Module Game

All game states and rules, it never sends messages, only changes the states. It would be testable without the network running

### Major methods

#### placeGold

Creates the piles. Every pile should have at least one nuggets, total should be exactly GoldTotal

Uses a random generator seed in main, so the same seed would give the same game

```
n = random integer in [GoldMinNumPiles, GoldMaxNumPiles]
add 0 at the front and GoldTotal at the end
sizes = differences between consecutive values
for i in 0 .. n - 1:
    Gold[in the different spots?[i]] = sizes[i]
goldRemaining = GoldTotal
```

#### addPlayer

```
if playerCount == MaxPlayers: return null
letter = 'A' + playerCount
repeat: spot = random room spot, until no gold and no active player is there
player = new Player(letter, name, address, spot)
player.visible = grid.visibleFrom(spot)
player.known = player.visible
players[playerCount] = player
playerCount = playerCount + 1
return player
```

#### quitPlayer

```
Player_active  = false // the slot stays
```

---

## Module Grid

This grid class reads the map, and keeps track of what exists/what does not exist on the grid. Variables include:

- cells; `char[rows][cols]`
- rows()
- cols()
- Char at(row, col) //for a given point, what exists there? (“.”,  “#”, “–”)

### Major methods

#### isVisible(from, to);

This method is a boolean function which determines from a given player's position on the map, what they can and can’t see.

```
For row
	For column
		Iterate through every ground point and call isVisible(row,col)
		If true
			plot the base map at that position
		If false
			Do not plot base map at that position
```

#### placeGold();

This method initializes the game by dropping at least GoldMinNumPiles and at most GoldMaxNumPiles gold piles on random room spots; each pile shall have a random number of nuggets.

- The total number of nuggets randomly placed should be the initial value of GoldTotal
- here the seed arg (optional) will be handled
- will include a series of getters for things that exist on the grid (location of players, lotion of gold, checking validity of map (are there walls?)
- will use .random

### Major data structures

- cells; `char[rows][cols]`

---

## Module Player

This module holds the information of one players letter, name gold amount position address active flag (@ sign), and both their previously known and currently visible gridpoints

### Major methods
no major methods

### Major data structures

- List: Known set of point objects (past)
- List: Visible set of point objects (current)

//visible + known = what parts of map player can see at any given time

---

## Module Point

Small class containing a pair of rows and columns. These point objects are a row/column pair used in Lists (living in Player class) of known and visible coordinates to determine what places on the base map will be visible to a client at a given time.


```
int row;
int col;
```

---

