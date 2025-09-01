
package cocoman.games.icmon.graphics;

import cocoman.games.icmon.actor.pokemon.Pokemon;
import cocoman.games.play.engine.actor.Graphics;
import cocoman.games.play.engine.actor.ImageGraphics;
import cocoman.games.play.math.Positionable;
import cocoman.games.play.math.Transform;
import cocoman.games.play.math.Vector;
import cocoman.games.play.window.Canvas;

import static cocoman.games.play.io.ResourcePath.getSprite;

/**
 * ???
 *
 * @author Hamza REMMAL (hamza.remmal@epfl.ch)
 */
public final class ICMonFighterInfoGraphics implements Graphics, Positionable {

    private final Vector position;

    private final ImageGraphics background;

    public ICMonFighterInfoGraphics(Vector position, Pokemon.PokemonProperties properties){
        // HR : set the position
        this.position = position;

        // HR : Add the background
        background = new ImageGraphics(getSprite("dialog"), 6f, 2f);
        background.setParent(this);
    }


    @Override
    public void draw(Canvas canvas) {
        // HR : Draw the background
        background.draw(canvas);
    }

    @Override
    public Transform getTransform() {
        return Transform.I.translated(getPosition().x, getPosition().y);
    }

    @Override
    public Vector getPosition() {
        return position;
    }

    @Override
    public Vector getVelocity() {
        return Vector.ZERO;
    }
}