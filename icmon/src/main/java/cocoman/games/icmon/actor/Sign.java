package cocoman.games.icmon.actor;

import cocoman.games.icmon.handler.ICMonInteractionVisitor;
import cocoman.games.play.areagame.area.Area;
import cocoman.games.play.areagame.handler.AreaInteractionVisitor;
import cocoman.games.play.math.DiscreteCoordinates;
import cocoman.games.play.math.Orientation;
import cocoman.games.play.window.Canvas;

import java.util.Collections;
import java.util.List;

/**
 * Class for Signs in Tow nto Interact with
 */
public class Sign extends ICMonActor {

    private final String text;
    /**
     * Constructor for the Actor
     *
     * @param owner       Area of the actor
     * @param orientation Orientation of the actor
     * @param coordinates Position of the actor
     */
    public Sign(Area owner, Orientation orientation, DiscreteCoordinates coordinates, String text) {
        super(owner, orientation, coordinates);
        this.text = text;
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICMonInteractionVisitor) v).interactWith(this , isCellInteraction);
    }

    @Override
    public boolean isViewInteractable() {
        return true;
    }

    @Override
    public boolean isCellInteractable() {
        return false;
    }

    @Override
    public boolean takeCellSpace() {
        return false;
    }

    @Override
    public void draw(Canvas canvas) {}

    public String getDialogText(){return text;}
}
