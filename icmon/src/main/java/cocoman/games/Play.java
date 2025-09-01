package cocoman.games;

import cocoman.games.icmon.ICMon;
import cocoman.games.play.engine.Game;
import cocoman.games.play.io.DefaultFileSystem;
import cocoman.games.play.io.FileSystem;
import cocoman.games.play.io.ResourceFileSystem;
import cocoman.games.play.io.ResourcePath;
import cocoman.games.play.recorder.RecordReplayer;
import cocoman.games.play.recorder.Recorder;
import cocoman.games.play.window.Window;
import cocoman.games.play.window.swing.SwingWindow;

/**
 * Main entry point.
 */
public class Play {

	/** One second in nano second */
    private static final float ONE_SEC = 1E9f;
	public static final int WINDOW_HEIGHT = 550;
	public static final int WINDOW_WIDTH = 550;

	/**
	 * Main entry point.
	 * @param args (Array of String): ignored
	 */
	public static void main(String[] args) {

		// Define cascading file system
		final FileSystem fileSystem = new ResourceFileSystem(DefaultFileSystem.INSTANCE);

        // Create a demo game and initialize corresponding texts
        final Game game = new ICMon();


        // Use Swing display
		final Window window = new SwingWindow(game.getTitle(), fileSystem, WINDOW_WIDTH, WINDOW_HEIGHT);
		window.registerFonts(ResourcePath.FONTS);
		
		Recorder recorder = new Recorder(window);
		RecordReplayer replayer = new RecordReplayer(window);
		try {

			if (game.begin(window, fileSystem)) {
				//recorder.start();
				//replayer.start("zelda.xml");

				// Use system clock to keep track of time progression
                long currentTime = System.nanoTime();
				long lastTime;
				final float frameDuration = ONE_SEC / game.getFrameRate();

				// Run until the user try to close the window
				while (!window.isCloseRequested()) {

					// Compute time interval
                    lastTime = currentTime;
                    currentTime = System.nanoTime();
					float deltaTime = (currentTime - lastTime);

                    try {
                        int timeDiff = Math.max(0, (int) (frameDuration - deltaTime));
                        Thread.sleep((int) (timeDiff / 1E6), (int) (timeDiff % 1E6));
                    } catch (InterruptedException e) {
                        System.out.println("Thread sleep interrupted");
                    }

                    currentTime = System.nanoTime();
                    deltaTime = (currentTime - lastTime) / ONE_SEC;

                    // Let the game do its stuff
                    game.update(deltaTime);

                    // Render and update input
                    window.update();
                    //recorder.update();
                    //replayer.update();
				}
			}
			//recorder.stop("zelda.xml");
			game.end();

		} finally {
			// Release resources
			window.dispose();
		}
	}

}
