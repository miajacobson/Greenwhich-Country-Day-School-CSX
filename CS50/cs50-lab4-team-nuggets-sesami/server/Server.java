import java.io.IOException;
import java.net.InetSocketAddress;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * Server - Main Function which starts up a new server and sets up play
 * @author Sean Mutunhire 11/9/26
 */

public class Server{
    private Map<InetSocketAddress, Player> playerSockets;
    private List<InetSocketAddress> spectatorSockets;
    private final Messenger messenger;
    private final Log log;

    // Message constants
    private char QUIT_KEY = 'Q';
    private String MSG_FULL = "QUIT Game is full: no more players can join.";
    private String MSG_NO_NAME = "QUIT Sorry - you must provide player's name.";
    private String MSG_THANKS_PLAYING = "Thanks for playing!";
    private String MSG_THANKS_WATCHING = "Thanks for watching!";
    private String MSG_GAME_OVER = "GAME OVER:";

    /**
     * Server - initialises the messenger module for sending and receiving messages
     * @param log - the object into which logs are placed
     * @throws Exception
     */
    public Server(Log log) throws IOException {
        // initialize the Messenger module
        this.log = (log != null) ? log : new Log(); // ensure this.log never null
        messenger = new Messenger(this.log); // may throw Exception upward
        this.playerSockets = new HashMap<>();
        this.spectatorSockets = new ArrayList<>();
    }

    boolean hasPlayer(InetSocketAddress address) {
        return playerSockets.containsKey(address);
    }

    /**
     * run - creates the thread which is going to block on client messages
     * @param game - the game object which contains all the logic of how the game is played
     */
    public void run(Game game) throws IOException {
        System.out.println("serverPort=" + messenger.getPort());

        playerSockets = new HashMap<>();
        spectatorSockets = new ArrayList<>();

        while (true) {
            Messenger.Message message;

            try { // BLOCK until a message arrives
                message = messenger.receive();
                if (message == null) {
                    return; // apparently the socket is closed
                } 
            } catch (IOException e) {
                log.e("Server: IOException in message receive", e);
                return; // fatal error
            }

            try { // handle the message
                log.v("Server: handle inbound message");
                handleMessage(message.getText(), game, message.getAddr());
            } catch (IOException e) {
                log.e("server: IOException in message handler", e);
                throw e; // fatal error
            }
        }
    }

    /**
     * handleMessage - recieves all the messages comming from clients and decides what to do with them
     * @param message - the message received from a client
     * @param game - the game object
     */
    void handleMessage(String message, Game game, InetSocketAddress address) throws IOException {
        String keyWord  = Protocol.firstWord(message);
        switch (keyWord) {
            case "PLAY":
                String rawName = Protocol.restOfMessage(message);
                if (rawName.isBlank()) {
                    sendTo(address, MSG_NO_NAME);
                    return;
                }
                Player player = game.addPlayer(Game.cleanName(rawName), address);

                if (player == null){
                    try{
                        sendTo(address, MSG_FULL);
                    } catch (IOException e){
                        throw e;
                    }
                } else{
                    playerSockets.put(address, player);
                    sendOk(address);
                    sendTo(address, "GRID " + game.getGrid().getNumRows() + " " + game.getGrid().getNumCols());
                    sendGold(address, 0, player.getPurse(), game.getGoldRemaining());
                    sendTo(address, "DISPLAY\n" + game.displayFor(player));
                }
                break;
            case "SPECTATE":
                game.addSpectator(address);
                if (!spectatorSockets.contains(address)){
                    spectatorSockets.add(address);
                }
                sendTo(address, "GRID " + game.getGrid().getNumRows() + " " + game.getGrid().getNumCols());
                sendGold(address, 0, 0, game.getGoldRemaining());
                sendTo(address, "DISPLAY\n" + game.spectatorDisplay());
                break;
            case "KEY":
                String rest = Protocol.restOfMessage(message);
                if (rest.length() != 1){
                    sendError(address, "wrong key pressed");
                    return;
                }
                int[] dir = directionFor(rest.charAt(0));
                char key = rest.charAt(0);

                if (!playerSockets.containsKey(address)){
                    if (key == QUIT_KEY){
                        sendQuit(address, MSG_THANKS_WATCHING);
                    } else {
                        sendError(address, "You can only use Q");
                    }
                } else {
                    if (key == QUIT_KEY){
                        sendQuit(address, MSG_THANKS_PLAYING);
                        game.quitPlayer(playerSockets.get(address));
                        playerSockets.remove(address);
                        return;
                    }

                    if (dir[0] == 0 && dir[1] == 0){
                        sendError(address, "unknown keystroke");
                        return;
                    }

                    boolean sprint = false;
                    if (dir[2] == 1){
                        sprint = true;
                    }
                    int goldCollected = game.move(playerSockets.get(address), dir[0], dir[1], sprint);

                    if (game.getGoldRemaining() == 0){
                        String summary = game.summary();
                        gameOver(summary);
                    }

                    //send all the clients the updated map
                    for (InetSocketAddress sock: playerSockets.keySet()){
                        try{
                            sendGold(sock, sock.equals(address) ? goldCollected : 0, playerSockets.get(sock).getPurse(), game.getGoldRemaining());
                            sendTo(sock, "DISPLAY\n" + game.displayFor(playerSockets.get(sock)));
                        } catch (IOException e){
                            throw e;
                        }
                    }
                    for (InetSocketAddress s : spectatorSockets){
                        sendGold(s, 0, 0, game.getGoldRemaining());
                    }
                    String specs = game.spectatorDisplay();
                    specs = "DISPLAY\n" + specs;
                    notifySpectators(specs);
                }
                break;
            default:
                sendError(address, "unknown key");
        }
    }

    /**
     * notifyClients - sends a message to all the clients
     * @param message - the String message to be sent to all clients
     */
    private void notifyClients(String message){
        //sends a message to all the clients
        for (InetSocketAddress addr: playerSockets.keySet()){
            try{
                sendTo(addr, message);
            } catch (IOException e){
                throw new RuntimeException(e);
            }
        }
        for (InetSocketAddress addr: spectatorSockets){
            try{
                sendTo(addr, message);
            } catch (IOException e){
                throw new RuntimeException(e);
            }
        }
    }

    /**
     * notifyPlayers - sends a message to all the players
     * @param message - the String message to be sent to all players
     */
    private void notifyPlayers(String message){
        for (InetSocketAddress addr: playerSockets.keySet()){
            try{
                sendTo(addr, message);
            } catch (IOException e){
                throw new RuntimeException(e);
            }
        }
    }

    /**
     * notifySpectators - sends a message to all the spectators
     * @param message - the String message to be sent to all spectators
     */
    private void notifySpectators(String message){
        for (InetSocketAddress addr: spectatorSockets){
            try{
                sendTo(addr, message);
            } catch (IOException e){
                throw new RuntimeException(e);
            }
        }
    }

    /**
     * gameOver - forces the clients to quit and sends the results
     * @param message - the results of the game
     */
    private void gameOver(String message){
        //stops the game and sends a summary of to everyone
        String m = MSG_GAME_OVER + "\n" + message;
        notifyClients("QUIT " + m);
        System.out.println(m);
        messenger.close();
        System.exit(0);
    }

    /**
     * directionFor - dictates the direction which a charactor moves depending on the key
     * @param key - the charactor clicked by the client
     * @return a list of the direction which the client moves
     */
    static int[] directionFor(char key){
        //returns (dr, dc) for h j k l y u b n, otherwise nothing.
        switch (key) {
            case 'k':
                return new int[] {-1, 0, 0};
            case 'j':
                return new int[] {1, 0, 0};
            case 'h':
                return new int[] {0, -1, 0};
            case 'l':
                return new int[] {0, 1, 0};
            case 'y':
                return new int[] {-1, -1, 0};
            case 'u':
                return new int[] {-1, 1, 0};
            case 'b':
                return new int[] {1, -1, 0};
            case 'n':
                return new int[] {1, 1, 0};
            case 'K':
                return new int[] {-1, 0, 1};
            case 'J':
                return new int[] {1, 0, 1};
            case 'H':
                return new int[] {0, -1, 1};
            case 'L':
                return new int[] {0, 1, 1};
            case 'Y':
                return new int[] {-1, -1, 1};
            case 'U':
                return new int[] {-1, 1, 1};
            case 'B':
                return new int[] {1, -1, 1};
            case 'N':
                return new int[] {1, 1, 1};
            default:
                return new int[] {0, 0, 0};
        }
    }

    /**
     * sendOk - sends the message OK to clients
     * @param to - the address of the client
     */
    void sendOk(InetSocketAddress to){
        String m = "OK " + playerSockets.get(to).getLetter();
        try{
            sendTo(to, m);
        } catch (IOException e){
            throw new RuntimeException(e);
        }
    }
    
    /**
     * sendGold - sends a message about the gold picked by a user
     * @param to - the address of the client
     * @param goldCollected - the amount of gold picked
     * @param goldRemaining - the goid amount that is yet to be collected
     */
    void sendGold(InetSocketAddress to, int goldCollected, int goldState, int goldRemaining){
        String gold = "GOLD " + goldCollected + " " + goldState + " " + goldRemaining;
        try{
            sendTo(to, gold);
        } catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    /**
     * sendQuit - forces a client to quit
     * @param to - the address of the client who is forced to quit
     * */
    void sendQuit(InetSocketAddress to, String message){
        String m = "QUIT " + message;
        try{
            sendTo(to, m);
        } catch (IOException e){
            throw new RuntimeException(e);
        }
    }
    
    /**
     * sendError - sends an error messages to a client if one arises
     * @param to - the address of the client receiving the error message
     * @param error - the String error message
     */
    void sendError(InetSocketAddress to, String error){
        String err = "ERROR " + error;
        try{
            sendTo(to, err);
        } catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    /**
     * sendTo - helper function to send a message to a client from the server
     * @param to - the address of the client
     * @param text - the string to be sent
     */
    void sendTo(InetSocketAddress to, String text) throws IOException {
        try{
            messenger.send(to, text);
        } catch (IOException e){
            throw e;
        }
    }
   
    /**
     * sendGold - sends a message about the gold picked by a user
     * @param to - the address of the client
     * @param goldAmount - the amount of gold picked
     */
    void sendGold(InetSocketAddress to, int goldAmount){
        String gold = "GOLD\n" + Integer.toString(goldAmount) + "\n";
        try{
            sendTo(to, gold);
        } catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    /**
     * sendQuit - forces a client to quit
     * @param to - the address of the client who is forced to quit
     * */
    void sendQuit(InetSocketAddress to){
        try{
            sendTo(to, "QUIT\n");
        } catch (IOException e){
            throw new RuntimeException(e);
        }
    }
    
    /**
     * main - the main function running the server itself
     * @param args - takes the following command line arguments: map.txt
     */
    public static void main(String[] args) throws IOException {
        Grid grid;
        Game game;
        Random rand;
        Map<String, Integer> gameDefaults = new HashMap<>();

        if (args.length == 0){
            System.err.println("Usage: provide the map file");
            System.exit(1);
        }

        //loop through the arguments:
        //if an arg starts with -- then take the string part and make it the key, take the next arg and make it the value then put the pair in the gameDefaults map
        //TODO: check that when a user gives non int there is an error, and also verify the ardInd + 1 issue to prevent index out of range
        int argInd = 1;
        while (argInd < args.length){
            if (args[argInd].startsWith("--")){
                String key = args[argInd].replaceAll("-", "");
                int value = Integer.parseInt(args[argInd + 1]);
                gameDefaults.put(key, value);
                argInd += 2;
            } else{
                argInd++;
            }
        }

        try {
            grid = new Grid(args[0], gameDefaults);
        } catch(IOException e){
            System.err.println("error: cannot read map file " + args[0]);
            System.exit(1);
            return;
        }

        //input arg checks
        if(grid.getMinPiles()<1){ //checks if minpiles<1
            System.err.println("error: minpiles must be at least 1");
            System.exit(1);

        }
        if(grid.getMinPiles()>grid.getMaxPiles()){ //checks if minpiles>maxpiles
            System.err.println("error: minpiles must be less than maxpiles");
            System.exit(1);
        }

        if(grid.getMaxPiles()>grid.getGoldTotal()){ //checks if maxpiles>goldtotal
            System.err.println("error: maxpiles cannot be larger than goldtotal");
            System.exit(1);
        }

        ValidateMap validator = new ValidateMap(grid); //validate map
        if(!validator.isValid(args[0])){
            System.err.println("error:" + args[0] + " is not a valid map");
            System.exit(1);
        }

        if (gameDefaults.containsKey("seed")){
            // game = new Game(grid, args[1]);
            int seed = gameDefaults.get("seed");
            rand = new Random(seed);
        } else {
            //seed with the date and time
            LocalDate obj = LocalDate.now();
            String date = obj.toString();
            date = date.replaceAll("-", "");
            int seed = Integer.parseInt(date);
            rand = new Random(seed);
        }
        game = new Game(grid, rand);
        
        try{
            Log log = new Log(System.err);
            Server server = new Server(log);
            server.run(game);
        } catch(IOException e){
            throw e;
        }
    }
    
}