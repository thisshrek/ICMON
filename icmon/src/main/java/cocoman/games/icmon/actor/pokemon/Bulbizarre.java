package cocoman.games.icmon.actor.pokemon;

import cocoman.games.icmon.actor.pokemon.actions.ICMonActionAttack;
import cocoman.games.icmon.actor.pokemon.actions.ICMonActionHeal;
import cocoman.games.icmon.actor.pokemon.actions.ICMonActionRunaway;
import cocoman.games.icmon.actor.pokemon.actions.ICMonActionSolarBeam;
import cocoman.games.play.areagame.area.Area;
import cocoman.games.play.math.DiscreteCoordinates;
import cocoman.games.play.math.Orientation;

public class Bulbizarre extends Pokemon {

    public Bulbizarre(Area owner, Orientation orientation, DiscreteCoordinates coordinates, boolean onArea){
        super(owner, orientation, coordinates, "bulbizarre", 1, 10, onArea);
        pokemonActions.add(new ICMonActionAttack(this));
        pokemonActions.add(new ICMonActionSolarBeam(this));
        pokemonActions.add(new ICMonActionHeal(this));
        pokemonActions.add(new ICMonActionRunaway());
    }

}
