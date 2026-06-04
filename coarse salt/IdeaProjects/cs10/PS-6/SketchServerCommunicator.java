import java.io.*;
import java.net.Socket;
import java.awt.Color;
import java.awt.Point;
import java.util.ArrayList;

/**
 * Handles communication between the server and one client, for SketchServer
 *
 * @author Chris Bailey-Kellogg, Dartmouth CS 10, Fall 2012; revised Winter 2014 to separate SketchServerCommunicator
 * @author Tim Pierson Dartmouth CS 10, provided for Winter 2025
 */
public class SketchServerCommunicator extends Thread {
	private Socket sock;					// to talk with client
	private BufferedReader in;				// from client
	private PrintWriter out;				// to client
	private SketchServer server;			// handling communication for

	public SketchServerCommunicator(Socket sock, SketchServer server) {
		this.sock = sock;
		this.server = server;
	}

	/**
	 * Sends a message to the client
	 * @param msg
	 */
	public void send(String msg) {
		out.println(msg);
	}

	/**
	 * Keeps listening for and handling (your code) messages from the client
	 */
	public void run() {
		try {
			System.out.println("someone connected");

			// Communication channel
			in = new BufferedReader(new InputStreamReader(sock.getInputStream()));
			out = new PrintWriter(sock.getOutputStream(), true);

			// Tell the client the current state of the world
			// TODO: YOUR CODE HERE

			// Keep getting and handling messages from the client
			String msg;
			while ((msg = in.readLine()) != null) {
				msg = msg.trim();
				if (msg.length() == 0) continue;

				// handle either "request: ..." or direct command messages
				if (msg.startsWith("request:")) {
					handleRequest(msg);
				}
				else {
					handleCommand(msg);
				}
			}


			// Clean up -- note that also remove self from server's list so it doesn't broadcast here
			server.removeCommunicator(this);
			out.close();
			in.close();
			sock.close();
		}
		catch (IOException e) {
			e.printStackTrace();
		}
	}

	private void handleRequest(String msg) {

		String[] t = msg.split(" ");
		if (t.length < 2) return;

		// Add: "request: add new shape <shape>"
		if (t.length >= 5 && t[1].equals("add")) {
			Shape s = parseShape(t, 4); // shape starts ar 4
			int id = server.getSketch().doNew(s);        // server assigns id
			server.broadcast("ADD " + id + " " + s.toString());
			return;
		}

		// Move: "request: move <id> by <dx> <dy>"
		if (t.length >= 6 && t[1].equals("move")) {
			int id = Integer.parseInt(t[2]);
			int dx = Integer.parseInt(t[4]);
			int dy = Integer.parseInt(t[5]);
			server.getSketch().doMoveBy(id, dx, dy);
			server.broadcast("MOVE " + id + " " + dx + " " + dy);
			return;
		}

		// Recolor: "request: recolor <id> <rgb>"
		if (t.length >= 4 && t[1].equals("recolor")) {
			int id = Integer.parseInt(t[2]);
			int rgb = Integer.parseInt(t[3]);
			server.getSketch().doRecolor(id, new Color(rgb));
			server.broadcast("RECOLOR " + id + " " + rgb);
			return;
		}

		// delet: "request: delete <id>"
		if (t.length >= 3 && t[1].equals("delete")) {
			int id = Integer.parseInt(t[2]);
			server.getSketch().doDelete(id);
			server.broadcast("DELETE " + id);
		}
	}

	private void handleCommand(String msg) {
		String[] t = msg.split(" ");
		if (t.length == 0) return;

		if (t[0].equals("MOVE") && t.length >= 4) {
			int id = Integer.parseInt(t[1]);
			int dx = Integer.parseInt(t[2]);
			int dy = Integer.parseInt(t[3]);
			server.getSketch().doMoveBy(id, dx, dy);
			server.broadcast(msg);
		}
		else if (t[0].equals("RECOLOR") && t.length >= 3) {
			int id = Integer.parseInt(t[1]);
			int rgb = Integer.parseInt(t[2]);
			server.getSketch().doRecolor(id, new Color(rgb));
			server.broadcast(msg);
		}
		else if (t[0].equals("DELETE") && t.length >= 2) {
			int id = Integer.parseInt(t[1]);
			server.getSketch().doDelete(id);
			server.broadcast(msg);
		}
	}

	private Shape parseShape(String[] t, int start) {

		String type = t[start];

		if (type.equals("ellipse")) {
			int x1 = Integer.parseInt(t[start + 1]);
			int y1 = Integer.parseInt(t[start + 2]);
			int x2 = Integer.parseInt(t[start + 3]);
			int y2 = Integer.parseInt(t[start + 4]);
			int rgb = Integer.parseInt(t[start + 5]);
			return new Ellipse(x1, y1, x2, y2, new Color(rgb));
		} else if (type.equals("segment")) {
			int x1 = Integer.parseInt(t[start + 1]);
			int y1 = Integer.parseInt(t[start + 2]);
			int x2 = Integer.parseInt(t[start + 3]);
			int y2 = Integer.parseInt(t[start + 4]);
			int rgb = Integer.parseInt(t[start + 5]);
			return new Segment(x1, y1, x2, y2, new Color(rgb));
		} else if (type.equals("rectangle")) {
			int x1 = Integer.parseInt(t[start + 1]);
			int y1 = Integer.parseInt(t[start + 2]);
			int x2 = Integer.parseInt(t[start + 3]);
			int y2 = Integer.parseInt(t[start + 4]);
			int rgb = Integer.parseInt(t[start + 5]);
			return new Rectangle(new Point(x1, y1), new Point(x2, y2), new Color(rgb));
		} else if (type.equals("polyline")) {
			int n = Integer.parseInt(t[start + 1]);
			int idx = start + 2;
			ArrayList<Point> pts = new ArrayList<>();
			for (int i = 0; i < n; i++) {
				int x = Integer.parseInt(t[idx++]);
				int y = Integer.parseInt(t[idx++]);
				pts.add(new Point(x, y));
			}
			int rgb = Integer.parseInt(t[idx]);

			Polyline pl = new Polyline(pts.get(0), new Color(rgb));
			for (int i = 1; i < pts.size(); i++) pl.addPoint(pts.get(i));
			return pl;
		}
		throw new IllegalArgumentException("unknown shape type: " + type);
	}
}
