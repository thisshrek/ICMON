package cocoman.games.icmon.area.maps;

import cocoman.games.icmon.actor.Door;
import cocoman.games.icmon.actor.npc.ICShopAssistant;
import cocoman.games.icmon.actor.pokemon.Dracofeu;
import cocoman.games.play.engine.actor.Background;
import cocoman.games.play.engine.actor.Foreground;
import cocoman.games.play.math.DiscreteCoordinates;
import cocoman.games.play.math.Orientation;
import cocoman.games.icmon.area.ICMonArea;

/**
 * Class for the Shop area
 */
public final class Shop extends ICMonArea {
    @Override
    public DiscreteCoordinates getPlayerSpawnPosition() {
        return new DiscreteCoordinates(4, 2);
    }

    @Override
    protected void createArea() {
        registerActor(new Background(this));
        registerActor(new Foreground(this));
        registerActor(new ICShopAssistant(this, Orientation.DOWN, new DiscreteCoordinates(4,6)));
        registerActor(new Dracofeu(this, Orientation.DOWN, new DiscreteCoordinates(6,6), true));
        registerActor(new Door(this, "town", new DiscreteCoordinates(25,19),
                new DiscreteCoordinates(3,1), new DiscreteCoordinates(4,1)));
    }

    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);
    }

    @Override
    public String getTitle() {
        return "shop";
    }

}