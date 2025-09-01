package cocoman.games.icmon.gamelogic.actions;

import cocoman.games.icmon.ICMon;
import cocoman.games.icmon.actor.ICMonActor;
import cocoman.games.icmon.actor.ICMonFightableActor;
import cocoman.games.icmon.actor.ICMonPlayer;
import cocoman.games.icmon.actor.npc.Garry;
import cocoman.games.icmon.actor.pokemon.Pokemon;
import cocoman.games.icmon.area.ICMonArea;
import cocoman.games.icmon.gamelogic.events.PokemonFightEvent;
import cocoman.games.icmon.gamelogic.fights.ICMonFight;
import cocoman.games.icmon.gamelogic.fights.PokemonSelectionMenu;
import cocoman.games.icmon.handler.SuspendWithEvent;
import cocoman.games.play.window.Sound;

/**
 * Action for starting the fight after selecting the pokemon
 */
public class AfterPokemonSelectionFightAction implements Action{
    private final ICMon icmon;
    private final ICMon.ICMonGameState gameState;
    private final ICMon.ICMonEventManager eventManager;
    private final ICMonFightableActor opponent;
    private final ICMonPlayer mainPlayer;
    private final PokemonSelectionMenu selectionMenu;

    public AfterPokemonSelectionFightAction(ICMon.ICMonEventManager eventManager, ICMon icmon, ICMon.ICMonGameState gameState, ICMonPlayer mainPlayer, PokemonSelectionMenu selectionMenu, ICMonFightableActor opponent){
        this.eventManager = eventManager;
        this.icmon = icmon;
        this.gameState = gameState;
        this.opponent = opponent;
        this.mainPlayer = mainPlayer;
        this.selectionMenu = selectionMenu;
    }
    @Override
    public void perform() {
        mainPlayer.setChosenPokemon(selectionMenu.choice());
        Sound sound = ((ICMonArea)mainPlayer.getOwnerArea()).getWindow().getSound("BattleSound.wav");
        ((ICMonArea)mainPlayer.getOwnerArea()).getWindow().playSound(sound, false, 1f, false, false, true);
        ICMonFight fightMenu;
        if (opponent instanceof Garry){
            fightMenu = new ICMonFight(mainPlayer.getChosenPokemon(), opponent.getChosenPokemon(), mainPlayer.getOwnerArea());
        } else {
            fightMenu = new ICMonFight(mainPlayer.getChosenPokemon(), (Pokemon) opponent, mainPlayer.getOwnerArea());
        }

        PokemonFightEvent fightEvent = new PokemonFightEvent(fightMenu,mainPlayer);
        fightEvent.onStart(new RegisterEventAction(eventManager,fightEvent));

        if(opponent instanceof Pokemon && ((Pokemon) opponent).properties().onArea()){
            ((Pokemon) opponent).regenerate();
            mainPlayer.recievePokemon((Pokemon) opponent);
        }

        mainPlayer.getChosenPokemon().regenerate();
        fightEvent.onComplete(new LeaveAreaAction((ICMonActor) opponent));
        fightEvent.onComplete(new ResumeEventAction(eventManager));
        gameState.message = new SuspendWithEvent(fightEvent, icmon, eventManager);
    }
}
