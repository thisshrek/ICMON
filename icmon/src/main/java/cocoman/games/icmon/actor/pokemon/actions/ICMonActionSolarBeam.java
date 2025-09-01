package cocoman.games.icmon.actor.pokemon.actions;

import cocoman.games.icmon.actor.pokemon.Bulbizarre;
import cocoman.games.icmon.actor.pokemon.Pokemon;
import cocoman.games.icmon.gamelogic.fights.ICMonFightAction;

/**
 * Bulbasaur's Signature Move
 */
public class ICMonActionSolarBeam implements ICMonFightAction {
    private final Pokemon.PokemonProperties bulbizarreProperties;

    public ICMonActionSolarBeam(Bulbizarre bulbizarre){
        this.bulbizarreProperties = bulbizarre.properties();
    }
    @Override
    public String name() {
        return "Solar Beam";
    }

    @Override
    public boolean doAction(Pokemon target) {
        target.takeDamage(bulbizarreProperties.damage()*3);
        return true;
    }
}
