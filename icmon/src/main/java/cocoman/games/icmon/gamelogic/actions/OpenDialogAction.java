package cocoman.games.icmon.gamelogic.actions;

import cocoman.games.icmon.actor.ICMonPlayer;
import cocoman.games.play.engine.actor.Dialog;

/**
 * Action for Opening a dialog
 */
public class OpenDialogAction implements Action{
    private final ICMonPlayer mainPlayer;
    private final String dialog;

    public OpenDialogAction(ICMonPlayer mainPlayer, String dialog){
        this.mainPlayer = mainPlayer;
        this.dialog = dialog;
    }

    @Override
    public void perform() {
        mainPlayer.openDialog(new Dialog(dialog));
    }
}
