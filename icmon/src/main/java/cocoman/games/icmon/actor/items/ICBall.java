package cocoman.games.icmon.actor.items;

import cocoman.games.icmon.actor.pokemon.Pokemon;
import cocoman.games.icmon.handler.ICMonInteractionVisitor;
import cocoman.games.play.areagame.area.Area;
import cocoman.games.play.areagame.handler.AreaInteractionVisitor;
import cocoman.games.play.math.DiscreteCoordinates;
import cocoman.games.play.window.Canvas;

import java.util.Collections;
import java.util.List;

/**
 * Class for ICBall
 */

public class ICBall extends ICMonItem{

    /** Pokemon contained within the PokeBall */
    private final Pokemon pokemon;


    public ICBall(Area owner, DiscreteCoordinates coordinates, Pokemon pokemon){
        super(owner, coordinates, "items/icball");
        this.pokemon = pokemon;
    }

    public Pokemon getPokemon() {
        return pokemon;
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    @Override
    public boolean isViewInteractable() {
        return true;
    }

    @Override
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICMonInteractionVisitor) v).interactWith(this , isCellInteraction);
    }
}
