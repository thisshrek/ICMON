package cocoman.games.icmon.gamelogic.actions;

import cocoman.games.icmon.actor.ICMonActor;

/**
 * Action for Leaving an area
 */
public class LeaveAreaAction implements Action{
    private final ICMonActor actor;

    public LeaveAreaAction(ICMonActor actor){
        this.actor = actor;
    }

    @Override
    public void perform() {
        actor.leaveArea();
    }
}
