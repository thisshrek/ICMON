package cocoman.games.icmon.handler;

import cocoman.games.icmon.ICMon;
import cocoman.games.icmon.gamelogic.actions.RequestPauseAction;
import cocoman.games.icmon.gamelogic.actions.RequestResumeAction;
import cocoman.games.icmon.gamelogic.actions.SuspendEventAction;
import cocoman.games.icmon.gamelogic.events.ICMonEvent;

/**
 * Suspension Event
 */
public class SuspendWithEvent extends GamePlayMessage{

    /** Event asking to suspend the other events */
    private final ICMonEvent event;

    /** Game in which the events are */
    private final ICMon icmon;

    /** Eventmanager managing the events in icmon */
    private final ICMon.ICMonEventManager eventManager;

    public SuspendWithEvent(ICMonEvent event, ICMon icmon, ICMon.ICMonEventManager eventManager){
        this.event = event;
        this.icmon = icmon;
        this.eventManager = eventManager;
    }

    @Override
    public void process(){
        if(event.getPauseMenu() != null) {
            eventManager.setPauseMenu(event.getPauseMenu());
            event.onStart(new RequestPauseAction(icmon));
            event.onStart(new SuspendEventAction(event, eventManager));
            event.onComplete(new RequestResumeAction(icmon));
            event.start();
        }

    }
}
