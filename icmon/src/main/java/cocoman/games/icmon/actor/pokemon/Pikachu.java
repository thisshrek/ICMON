package cocoman.games.icmon.actor.pokemon;

import cocoman.games.icmon.actor.pokemon.actions.ICMonActionAttack;
import cocoman.games.icmon.actor.pokemon.actions.ICMonActionRunaway;
import cocoman.games.icmon.actor.pokemon.actions.ICMonActionThunderbolt;
import cocoman.games.play.areagame.area.Area;
import cocoman.games.play.math.DiscreteCoordinates;
import cocoman.games.play.math.Orientation;

public class Pikachu extends Pokemon {

    public Pikachu(Area owner, Orientation orientation, DiscreteCoordinates coordinates, boolean onArea){
        super(owner, orientation, coordinates, "pikachu", 2, 10, onArea);
        pokemonActions.add(new ICMonActionAttack(this));
        pokemonActions.add(new ICMonActionThunderbolt(this));
        pokemonActions.add(new ICMonActionRunaway());
    }

}
