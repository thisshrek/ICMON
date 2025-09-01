package cocoman.games.icmon.gamelogic.actions;

import cocoman.games.icmon.ICMon;

public class RequestPauseAction implements Action {

    private final ICMon icmon;
    public RequestPauseAction(ICMon icmon){
        this.icmon = icmon;
    }

    @Override
    public void perform() {
        icmon.requestPause();
    }
}
