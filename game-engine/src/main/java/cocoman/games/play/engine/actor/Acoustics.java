package cocoman.games.play.engine.actor;

import cocoman.games.play.window.Audio;


public interface Acoustics {

    /**
     * Play itself on specified Audio context.
     * @param audio (Audio) target, not null
     */
    void bip(Audio audio);
}
