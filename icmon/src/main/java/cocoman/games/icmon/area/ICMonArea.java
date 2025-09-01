package cocoman.games.icmon.area;

import cocoman.games.play.areagame.area.Area;
import cocoman.games.play.io.FileSystem;
import cocoman.games.play.math.DiscreteCoordinates;
import cocoman.games.play.window.Window;
import cocoman.games.icmon.ICMon;

/**
 * Class for an area of ICMon
 */
public abstract class ICMonArea extends Area {

    protected ICMonBehavior behavior;
    private Window window;
    protected abstract void createArea();

    /**
     * get the Spawn Position of the player when he enters the area
     * @return DiscreteCoordinates of the spawn position
     */
    public abstract DiscreteCoordinates getPlayerSpawnPosition();

    @Override
    public boolean begin(Window window, FileSystem fileSystem) {
        if (super.begin(window, fileSystem)) {
            behavior = new ICMonBehavior(window, getTitle());
            this.window = window;
            setBehavior(behavior);
            createArea();
            return true;
        }
        return false;
    }

    @Override
    public final float getCameraScaleFactor() {
        return ICMon.CAMERA_SCALE_FACTOR;
    }
    public Window getWindow(){return window;}
}
