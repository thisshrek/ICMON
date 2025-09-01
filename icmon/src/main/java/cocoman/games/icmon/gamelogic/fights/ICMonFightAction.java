package cocoman.games.icmon.gamelogic.fights;

import cocoman.games.icmon.actor.pokemon.Pokemon;

/**
 * ???
 *
 * @author Hamza REMMAL (hamza.remmal@epfl.ch)
 */
public interface ICMonFightAction {

    String name();

    boolean doAction(Pokemon target);

}
