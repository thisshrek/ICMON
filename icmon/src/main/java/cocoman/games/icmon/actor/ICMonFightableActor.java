package cocoman.games.icmon.actor;

import cocoman.games.icmon.actor.pokemon.Pokemon;
import cocoman.games.play.areagame.actor.Interactable;

/**
 * Interface for a fightable actor (Pokemons,Npcs like garry etc)
 */
public interface ICMonFightableActor extends Interactable {

    /** get the Pokemon of the opponent */
    Pokemon getChosenPokemon();
}
