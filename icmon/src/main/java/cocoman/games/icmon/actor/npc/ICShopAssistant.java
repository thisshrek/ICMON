package cocoman.games.icmon.actor.npc;

import cocoman.games.icmon.handler.ICMonInteractionVisitor;
import cocoman.games.play.areagame.area.Area;
import cocoman.games.play.areagame.handler.AreaInteractionVisitor;
import cocoman.games.play.math.DiscreteCoordinates;
import cocoman.games.play.math.Orientation;

/**
 * Class for the shop assistant
 */
public class ICShopAssistant extends NPCActor{
    public ICShopAssistant(Area owner, Orientation orientation, DiscreteCoordinates coordinates){
        super(owner, orientation, coordinates, "actors/assistant");
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICMonInteractionVisitor) v).interactWith(this , isCellInteraction);
    }


}
