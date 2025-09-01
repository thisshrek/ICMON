package cocoman.games.icmon.actor.npc;

import cocoman.games.icmon.actor.ICMonFightableActor;
import cocoman.games.icmon.actor.pokemon.Bulbizarre;
import cocoman.games.icmon.actor.pokemon.Latios;
import cocoman.games.icmon.actor.pokemon.Nidoqueen;
import cocoman.games.icmon.actor.pokemon.Pokemon;
import cocoman.games.icmon.handler.ICMonInteractionVisitor;
import cocoman.games.play.areagame.area.Area;
import cocoman.games.play.areagame.handler.AreaInteractionVisitor;
import cocoman.games.play.math.DiscreteCoordinates;
import cocoman.games.play.math.Orientation;

import java.util.Random;
import java.util.ArrayList;
import java.util.List;

/**
 * Class for Garry
 */
public class Garry extends NPCActor implements ICMonFightableActor {
    private final List<Pokemon> pokemons;
    public Garry(Area owner, Orientation orientation, DiscreteCoordinates coordinates){
        super(owner, orientation, coordinates, "actors/garry");
        pokemons = new ArrayList<>();
        pokemons.add(new Nidoqueen(owner, Orientation.DOWN, new DiscreteCoordinates(6,6), false));
        pokemons.add(new Bulbizarre(owner, Orientation.DOWN, new DiscreteCoordinates(6,6), false));
        pokemons.add(new Latios(owner, Orientation.DOWN, new DiscreteCoordinates(6,6), false));
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICMonInteractionVisitor) v).interactWith(this , isCellInteraction);
    }

    @Override
    public Pokemon getChosenPokemon(){
        Random rand = new Random();
        return pokemons.get(rand.nextInt(0,pokemons.size()));
    }

}
