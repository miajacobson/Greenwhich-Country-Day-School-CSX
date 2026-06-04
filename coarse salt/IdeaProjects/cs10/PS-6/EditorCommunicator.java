import java.awt.*;
import java.io.*;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
/**
 * Handles communication to/from the server for the editor
 *
 * @author Chris Bailey-Kellogg, Dartmouth CS 10, Fall 2012
 * @author Chris Bailey-Kellogg; overall structure substantially revised Winter 2014
 * @author Travis Peters, Dartmouth CS 10, Winter 2015; remove EditorCommunicatorStandalone (use echo server for testing)
 * @author Tim Pierson Dartmouth CS 10, provided for Winter 2025
 */
public class EditorCommunicator extends Thread {
	private PrintWriter out;		// to server
	private BufferedReader in;		// from server
	protected Editor editor;		// handling communication for

	/**
	 * Establishes connection and in/out pair
	 */
	public EditorCommunicator(String serverIP, Editor editor) {
		this.editor = editor;
		System.out.println("connecting to " + serverIP + "...");
		try {
			//Socket sock = new Socket(serverIP, 4242);
			Socket sock = new Socket();
			sock.connect(new InetSocketAddress(serverIP, 4242), 2000);
			out = new PrintWriter(sock.getOutputStream(), true);
			in = new BufferedReader(new InputStreamReader(sock.getInputStream()));
			System.out.println("...connected");
		}
		catch (IOException e) {
			System.err.println("couldn't connect");
			System.exit(-1);
		}
	}

	/**
	 * Sends message to the server
	 */
	public void send(String msg) {
		out.println(msg);
	}

	/**
	 * Keeps listening for and handling (your code) messages from the server
	 */
	public void run() {
		try {
			// Handle messages
			// TODO: YOUR CODE HERE
			String msg;
			while((msg = in.readLine()) != null){
				System.out.println("RECV: " + msg);
				handleMessage(msg);
				editor.repaint();

			}
		}
		catch (IOException e) {
			e.printStackTrace();
		}
		finally {
			System.out.println("server hung up");
		}
	}

	// Send editor requests to the server
	// TODO: YOUR CODE HERE

	public void handleMessage(String msg){
		// Expecting messages like
		// request: add new shape <shape>
		// request: recolor <id> <rgb>
		// request: delete <id>
		// request: move <id> by <dx> <dy>

		msg = msg.trim();
		if (msg.length() == 0) return;

		String[] tokens = msg.split(" ");

		//sketch server commands
		if (tokens[0].equals("ADD")) {
			handleAdd(tokens);
			return;
		}
		if (tokens[0].equals("MOVE")) {
			int id = Integer.parseInt(tokens[1]);
			int dx = Integer.parseInt(tokens[2]);
			int dy = Integer.parseInt(tokens[3]);
			editor.getSketch().doMoveBy(id, dx, dy);
			return;
		}
		if (tokens[0].equals("RECOLOR")) {
			int id = Integer.parseInt(tokens[1]);
			int rgb = Integer.parseInt(tokens[2]);
			editor.getSketch().doRecolor(id, new Color(rgb, true));
			return;
		}
		if (tokens[0].equals("DELETE")) {
			int id = Integer.parseInt(tokens[1]);
			editor.getSketch().doDelete(id);
			return;
		}

		if (!tokens[0].equals("request:")) return;


		Sketch sketch = editor.getSketch();

		// Add
		if (tokens.length >= 5 && tokens[1].equals("add")) {
			// tokens[2] = new, tokens[3] = shape and shape starts at tokens[4]
			String shapeType = tokens[4];

			if (shapeType.equals("ellipse")) {
				// ellipse x1 y1 x2 y2 rgb
				int x1 = Integer.parseInt(tokens[5]);
				int y1 = Integer.parseInt(tokens[6]);
				int x2 = Integer.parseInt(tokens[7]);
				int y2 = Integer.parseInt(tokens[8]);
				int rgb = Integer.parseInt(tokens[9]);
				sketch.doNew(new Ellipse(x1, y1, x2, y2, new Color(rgb, true)));
			}
			else if (shapeType.equals("segment")) {
				// segment x1 y1 x2 y2 rgb
				int x1 = Integer.parseInt(tokens[5]);
				int y1 = Integer.parseInt(tokens[6]);
				int x2 = Integer.parseInt(tokens[7]);
				int y2 = Integer.parseInt(tokens[8]);
				int rgb = Integer.parseInt(tokens[9]);
				sketch.doNew(new Segment(x1, y1, x2, y2, new Color(rgb, true)));
			}
			else if (shapeType.equals("rectangle")) {
				// rectangle x1 y1 x2 y2 rgb
				int x1 = Integer.parseInt(tokens[5]);
				int y1 = Integer.parseInt(tokens[6]);
				int x2 = Integer.parseInt(tokens[7]);
				int y2 = Integer.parseInt(tokens[8]);
				int rgb = Integer.parseInt(tokens[9]);
				sketch.doNew(new Rectangle(new Point(x1, y1), new Point(x2, y2), new Color(rgb, true)));
			}
			else if (shapeType.equals("polyline")) {
				// polyline n x1 y1 x2 y2 ... rgb
				int n = Integer.parseInt(tokens[5]);
				int idx = 6;
				ArrayList<Point> pts = new ArrayList<Point>();
				for (int i = 0; i < n; i++) {
					int x = Integer.parseInt(tokens[idx++]);
					int y = Integer.parseInt(tokens[idx++]);
					pts.add(new Point(x, y));
				}
				int rgb = Integer.parseInt(tokens[idx]);
				sketch.doNew(new Polyline(pts, new Color(rgb, true)));
			}

			return;
		}
		//recolor
		if (tokens.length >= 4 && tokens[1].equals("recolor")) {
			int id = Integer.parseInt(tokens[2]);
			int rgb = Integer.parseInt(tokens[3]);
			sketch.doRecolor(id, new Color(rgb, true));
			return;
		}

		// Delete
		if (tokens.length >= 3 && tokens[1].equals("delete")) {
			int id = Integer.parseInt(tokens[2]);
			sketch.doDelete(id);
			return;
		}

		// Move
		if (tokens.length >= 6 && tokens[1].equals("move")) {
			int id = Integer.parseInt(tokens[2]);
			// tokens[3] should be "by"
			int dx = Integer.parseInt(tokens[4]);
			int dy = Integer.parseInt(tokens[5]);
			sketch.doMoveBy(id, dx, dy);
		}

	}

	//for sketch server ADD
	private void handleAdd(String[] tokens) {

		int id = Integer.parseInt(tokens[1]);
		String shapeType = tokens[2];
		Sketch sketch = editor.getSketch();

		if (shapeType.equals("ellipse")) {
			int x1 = Integer.parseInt(tokens[3]);
			int y1 = Integer.parseInt(tokens[4]);
			int x2 = Integer.parseInt(tokens[5]);
			int y2 = Integer.parseInt(tokens[6]);
			int rgb = Integer.parseInt(tokens[7]);
			sketch.doAdd(id, new Ellipse(x1, y1, x2, y2, new Color(rgb, true)));
		}
		else if (shapeType.equals("segment")) {
			int x1 = Integer.parseInt(tokens[3]);
			int y1 = Integer.parseInt(tokens[4]);
			int x2 = Integer.parseInt(tokens[5]);
			int y2 = Integer.parseInt(tokens[6]);
			int rgb = Integer.parseInt(tokens[7]);
			sketch.doAdd(id, new Segment(x1, y1, x2, y2, new Color(rgb, true)));
		}
		else if (shapeType.equals("rectangle")) {
			int x1 = Integer.parseInt(tokens[3]);
			int y1 = Integer.parseInt(tokens[4]);
			int x2 = Integer.parseInt(tokens[5]);
			int y2 = Integer.parseInt(tokens[6]);
			int rgb = Integer.parseInt(tokens[7]);
			sketch.doAdd(id, new Rectangle(new Point(x1, y1), new Point(x2, y2), new Color(rgb, true)));
		}
		else if (shapeType.equals("polyline")) {
			int n = Integer.parseInt(tokens[3]);
			int idx = 4;
			ArrayList<Point> pts = new ArrayList<Point>();
			for (int i = 0; i < n; i++) {
				int x = Integer.parseInt(tokens[idx++]);
				int y = Integer.parseInt(tokens[idx++]);
				pts.add(new Point(x, y));
			}
			int rgb = Integer.parseInt(tokens[idx]);

			Polyline pl = new Polyline(pts.get(0), new Color(rgb));
			for (int i = 1; i < pts.size(); i++) pl.addPoint(pts.get(i));

			sketch.doAdd(id, pl);
		}
	}

	public void requestNew(Shape shape){
		send ("request: add new shape " + shape);
	}

	public void requestRecolor(int id, Color newColor){
		send ("request: recolor " + id + " " + newColor.getRGB());
	}

	public void requestDelete(int id){
		send ("request: delete " + id);

	}

	public void requestMoveBY(int id, int dx, int dy){
		send ("request: move " + id + " by " + dx + " " +  dy);
	}
}
