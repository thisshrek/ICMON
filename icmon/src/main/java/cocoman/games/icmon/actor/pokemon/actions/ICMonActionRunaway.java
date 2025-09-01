package cocoman.games.icmon.actor.pokemon.actions;

import cocoman.games.icmon.actor.pokemon.Pokemon;
import cocoman.games.icmon.gamelogic.fights.ICMonFightAction;

/**
 * Run away from a fight
 */
public class ICMonActionRunaway implements ICMonFightAction {
    @Override
    public String name() {
        return "Run away";
    }

    @Override
    public boolean doAction(Pokemon target) {
        return false;
    }
}
