package cocoman.games.icmon.area.maps;

import cocoman.games.icmon.actor.Door;
import cocoman.games.icmon.actor.pokemon.Bulbizarre;
import cocoman.games.play.engine.actor.Background;
import cocoman.games.play.engine.actor.Foreground;
import cocoman.games.play.math.DiscreteCoordinates;
import cocoman.games.play.math.Orientation;
import cocoman.games.icmon.area.ICMonArea;

/**
 * Class for the arena area
 */
public final class Arena extends ICMonArea {
    @Override
    public DiscreteCoordinates getPlayerSpawnPosition() {
        return new DiscreteCoordinates(4, 2);
    }

    @Override
    protected void createArea() {
        registerActor(new Background(this));
        registerActor(new Foreground(this));
        registerActor(new Door(this, "town", new DiscreteCoordinates(20,15),
                new DiscreteCoordinates(4,1), new DiscreteCoordinates(5,1)));
        registerActor(new Bulbizarre(this, Orientation.DOWN, new DiscreteCoordinates(6,6), true));
    }

    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);
    }

    @Override
    public String getTitle() {
        return "arena";
    }

}