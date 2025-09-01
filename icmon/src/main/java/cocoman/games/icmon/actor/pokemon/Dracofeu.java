package cocoman.games.icmon.actor.pokemon;

import cocoman.games.icmon.actor.pokemon.actions.ICMonActionAttack;
import cocoman.games.icmon.actor.pokemon.actions.ICMonActionHadesFlame;
import cocoman.games.icmon.actor.pokemon.actions.ICMonActionHeal;
import cocoman.games.play.areagame.area.Area;
import cocoman.games.play.math.DiscreteCoordinates;
import cocoman.games.play.math.Orientation;

public class Dracofeu extends Pokemon {

    public Dracofeu(Area owner, Orientation orientation, DiscreteCoordinates coordinates, boolean onArea){
        super(owner, orientation, coordinates, "dracofeu", 1, 10, onArea);
        pokemonActions.add(new ICMonActionHadesFlame(this));
        pokemonActions.add(new ICMonActionAttack(this));
        pokemonActions.add(new ICMonActionHeal(this));
    }

}
