package cocoman.games.icmon.actor.pokemon.actions;

import cocoman.games.icmon.actor.pokemon.Pokemon;
import cocoman.games.icmon.gamelogic.fights.ICMonFightAction;

/**
 * Healing a pokemon
 */
public class ICMonActionHeal implements ICMonFightAction {
    private final Pokemon pokemon;

    public ICMonActionHeal(Pokemon pokemon){
        this.pokemon = pokemon;
    }
    @Override
    public String name() {
        return "Heal";
    }

    @Override
    public boolean doAction(Pokemon target) {
        pokemon.heal();
        return true;
    }


}
