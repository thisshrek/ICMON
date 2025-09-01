package cocoman.games.icmon.handler;

import cocoman.games.icmon.actor.Door;
import cocoman.games.icmon.actor.ICMonPlayer;
import cocoman.games.icmon.actor.items.ICBall;
import cocoman.games.icmon.actor.npc.Garry;
import cocoman.games.icmon.actor.npc.ICShopAssistant;
import cocoman.games.icmon.actor.npc.ProfOak;
import cocoman.games.icmon.actor.pokemon.Pokemon;
import cocoman.games.icmon.area.ICMonBehavior;
import cocoman.games.play.areagame.handler.AreaInteractionVisitor;
import cocoman.games.icmon.actor.Sign;


/**
 * Interface to assign a default empty interaction with every interactable
 */
public interface ICMonInteractionVisitor extends AreaInteractionVisitor {

    default void interactWith(ICMonBehavior.ICMonCell icmonCell, boolean isCellInteraction){}

    default void interactWith(ICMonPlayer player, boolean isCellInteraction){}

    default void interactWith(ICBall ball, boolean isCellInteraction){}

    default void interactWith(ICShopAssistant assistant, boolean isCellInteraction){}

    default void interactWith(Door door, boolean isCellInteraction){}

    default void interactWith(Pokemon pokemon, boolean isCellInteraction){}

    default void interactWith(ProfOak oak, boolean isCellInteraction){}

    default void interactWith(Garry garry, boolean isCellInteraction){}

    default void interactWith(Sign sign, boolean isCellInteraction){}

}
