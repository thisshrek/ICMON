package cocoman.games.play.engine.actor;

import cocoman.games.play.engine.Updatable;
import cocoman.games.play.math.Orientation;
import cocoman.games.play.math.Positionable;
import cocoman.games.play.math.RegionOfInterest;
import cocoman.games.play.window.Canvas;

/**
 * ???
 */
public class OrientedAnimation implements Updatable, Graphics {

    private final Animation animationsUP;
    private final Animation animationsDOWN;
    private final Animation animationsLEFT;
    private final Animation animationsRIGHT;

    private Animation current;

    public OrientedAnimation(String name, int duration, Orientation orientation, Positionable parent) {

        var spritesUP = new Sprite[4];
        var spritesDOWN = new Sprite[4];
        var spritesLEFT = new Sprite[4];
        var spritesRIGHT = new Sprite[4];

        for(int i = 0; i<4; i++){
            spritesUP[i] = new RPGSprite(name, 1, 1.3125f, parent, new RegionOfInterest(32, i * 21, 16, 21));
            spritesDOWN[i] = new RPGSprite(name, 1, 1.3125f, parent, new RegionOfInterest(0, i * 21, 16, 21));
            spritesLEFT[i] = new RPGSprite(name, 1, 1.3125f, parent, new RegionOfInterest(16, i * 21, 16, 21));
            spritesRIGHT[i] = new RPGSprite(name, 1, 1.3125f, parent, new RegionOfInterest(48, i * 21, 16, 21));
        }

        animationsUP = new Animation(duration, spritesUP);
        animationsDOWN = new Animation(duration, spritesDOWN);
        animationsLEFT = new Animation(duration, spritesLEFT);
        animationsRIGHT = new Animation(duration, spritesRIGHT);

        // HR : Kick-start - first configuration
        orientate(orientation);
    }

    @Override
    public void update(float deltaTime) {
        current.update(deltaTime);
    }

    @Override
    public void draw(Canvas canvas) {
        current.draw(canvas);
    }

    /**
     * ???
     * @param orientation ???
     */
    public void orientate(Orientation orientation){
        current = switch (orientation){
            case UP -> animationsUP;
            case DOWN -> animationsDOWN;
            case LEFT -> animationsLEFT;
            case RIGHT -> animationsRIGHT;
        };
    }

    /**
     * ???
     */
    public void reset(){
        animationsUP.reset();
        animationsDOWN.reset();
        animationsLEFT.reset();
        animationsRIGHT.reset();
    }

}
