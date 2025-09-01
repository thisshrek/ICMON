package cocoman.games.icmon.actor.npc;

import cocoman.games.icmon.handler.ICMonInteractionVisitor;
import cocoman.games.play.areagame.area.Area;
import cocoman.games.play.areagame.handler.AreaInteractionVisitor;
import cocoman.games.play.math.DiscreteCoordinates;
import cocoman.games.play.math.Orientation;

/**
 * Class for Proffesor Oak
 */
public class ProfOak extends NPCActor{
    public ProfOak(Area owner, Orientation orientation, DiscreteCoordinates coordinates){
        super(owner, orientation, coordinates, "actors/prof-oak");
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICMonInteractionVisitor) v).interactWith(this , isCellInteraction);
    }


}
