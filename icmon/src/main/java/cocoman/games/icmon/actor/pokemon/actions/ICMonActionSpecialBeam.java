package cocoman.games.icmon.actor.pokemon.actions;

import cocoman.games.icmon.actor.pokemon.Latios;
import cocoman.games.icmon.actor.pokemon.Pokemon;
import cocoman.games.icmon.gamelogic.fights.ICMonFightAction;

/**
 * Latios's Signature Move
 */
public class ICMonActionSpecialBeam implements ICMonFightAction {
    private final Pokemon.PokemonProperties latiosProperties;

    public ICMonActionSpecialBeam(Latios latios){
        this.latiosProperties = latios.properties();
    }
    @Override
    public String name() {
        return "Special Beam";
    }

    @Override
    public boolean doAction(Pokemon target) {
        target.takeDamage(latiosProperties.damage()*2);
        return true;
    }
}
