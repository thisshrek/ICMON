package cocoman.games.play.engine;

import cocoman.games.play.engine.actor.Draggable;

public class DragHelper {
	private static Draggable currentDraggedElement;
	
	public static Draggable getCurrentDraggedElement() {
		return currentDraggedElement;
	}
	
	public static void setCurrentDraggedElement(Draggable newElement) {
		currentDraggedElement = newElement;
	}
}
