package cocoman.games.icmon.handler;

import cocoman.games.icmon.ICMon;

public class RestartMessage extends GamePlayMessage{

    /** Gamestate getting this message */
    private final ICMon.ICMonGameState gameState;

    public RestartMessage(ICMon.ICMonGameState gameState){
        this.gameState = gameState;
    }

    @Override
    public void process() {
        gameState.restart();
    }
}
