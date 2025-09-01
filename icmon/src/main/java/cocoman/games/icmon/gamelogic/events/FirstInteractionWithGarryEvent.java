package cocoman.games.icmon.gamelogic.events;

import cocoman.games.icmon.ICMon;
import cocoman.games.icmon.actor.ICMonPlayer;
import cocoman.games.icmon.actor.npc.Garry;
import cocoman.games.icmon.actor.npc.ICShopAssistant;
import cocoman.games.icmon.gamelogic.actions.LogAction;
import cocoman.games.icmon.gamelogic.fights.PokemonSelectionMenu;
import cocoman.games.play.engine.actor.Dialog;

import static cocoman.games.icmon.ICMon.CAMERA_SCALE_FACTOR;

public class FirstInteractionWithGarryEvent extends ICMonEvent {

    private final ICMon.ICMonGameState gameState;

    /**
     * Default constructor
     * @param mainPlayer target player
     * @param gameState .
     */
    public FirstInteractionWithGarryEvent(ICMonPlayer mainPlayer, ICMon.ICMonGameState gameState){
        super(mainPlayer);
        this.gameState = gameState;
        onStart(new LogAction("First Interaction with Garry Event started"));
        onComplete(new LogAction("First Interaction with Garry Event ended"));
    }
    @Override
    public void update(float deltaTime) {
    }

    @Override
    public void interactWith(Garry garry , boolean isCellInteraction){
        PokemonSelectionMenu selectionMenu = new PokemonSelectionMenu(CAMERA_SCALE_FACTOR, super.mainPlayer.getOwnerArea().getKeyboard(), super.mainPlayer.getPokemons());
        gameState.selectPokemon(garry,selectionMenu);
        complete();
    }

    @Override
    public void interactWith(ICShopAssistant assistant , boolean isCellInteraction){
        super.mainPlayer.openDialog(new Dialog("first_interaction_with_garry_event_icshopassistant"));
    }
}
