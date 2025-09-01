package cocoman.games.icmon.actor.pokemon.actions;

import cocoman.games.icmon.actor.pokemon.Pikachu;
import cocoman.games.icmon.actor.pokemon.Pokemon;
import cocoman.games.icmon.gamelogic.fights.ICMonFightAction;

/**
 * Pikachu's Signature Move
 */
public class ICMonActionThunderbolt implements ICMonFightAction {
    private final Pokemon.PokemonProperties pikachuProperties;

    public ICMonActionThunderbolt(Pikachu pikachu){
        this.pikachuProperties = pikachu.properties();
    }
    @Override
    public String name() {
        return "Thunderbolt";
    }

    @Override
    public boolean doAction(Pokemon target) {
        target.takeDamage(pikachuProperties.damage()*2);
        return true;
    }
}
