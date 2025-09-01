package cocoman.games.icmon.actor.pokemon.actions;

import cocoman.games.icmon.actor.pokemon.Dracofeu;
import cocoman.games.icmon.actor.pokemon.Pokemon;
import cocoman.games.icmon.gamelogic.fights.ICMonFightAction;

/**
 * Charizard's Signature Move
 */
public class ICMonActionHadesFlame implements ICMonFightAction {
    private final Pokemon.PokemonProperties dracofeuProperties;

    public ICMonActionHadesFlame(Dracofeu dracofeu){
        this.dracofeuProperties = dracofeu.properties();
    }
    @Override
    public String name() {
        return "Hades Flame";
    }

    @Override
    public boolean doAction(Pokemon target) {
        target.takeDamage(dracofeuProperties.damage()*2);
        return true;
    }
}
