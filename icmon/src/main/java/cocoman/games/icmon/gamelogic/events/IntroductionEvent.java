package cocoman.games.icmon.gamelogic.events;

import cocoman.games.icmon.actor.ICMonPlayer;
import cocoman.games.icmon.gamelogic.actions.LogAction;
import cocoman.games.icmon.gamelogic.actions.OpenDialogAction;

/**
 * Introduction event
 */
public class IntroductionEvent extends ICMonEvent {

    /**
     * Default constructor
     * @param mainplayer mainplayer of the game
     */
    public IntroductionEvent(ICMonPlayer mainplayer){
        super(mainplayer);
        onStart(new LogAction("Introduction Event started"));
        onComplete(new LogAction("Introduction Event ended"));
        onStart(new OpenDialogAction(mainPlayer, "welcome_to_icmon"));
    }

    @Override
    public void update(float deltaTime) {
        complete();
    }
}
