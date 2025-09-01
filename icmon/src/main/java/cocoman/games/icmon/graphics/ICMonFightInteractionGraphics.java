package cocoman.games.icmon.graphics;

import cocoman.games.play.engine.actor.Graphics;
import cocoman.games.play.engine.actor.ImageGraphics;
import cocoman.games.play.window.Canvas;

import static cocoman.games.play.io.ResourcePath.getBackground;

/**
 * ???
 *
 * @author Hamza REMMAL (hamza.remmal@epfl.ch)
 */
public abstract class ICMonFightInteractionGraphics implements Graphics {

    private final ImageGraphics background;

    protected ICMonFightInteractionGraphics(float scaleFactor){
        background = new ImageGraphics(getBackground("fight_interaction_background"), scaleFactor, scaleFactor / 3);
    }

    @Override
    public void draw(Canvas canvas) {
        background.draw(canvas);
    }

}
