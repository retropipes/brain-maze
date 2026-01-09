/*  BrainMaze: A Maze-Solving Game
Copyright (C) 2008-2012 Eric Ahnell

Any questions should be directed to the author via email at: products@puttysoftware.com
 */
package com.puttysoftware.brainmaze.resourcemanagers;

import org.retropipes.diane.asset.ogg.DianeOggPlayer;

public class MusicManager {
    private static final String DEFAULT_LOAD_PATH = "/com/puttysoftware/brainmaze/resources/music/";
    private static String LOAD_PATH = MusicManager.DEFAULT_LOAD_PATH;
    private static Class<?> LOAD_CLASS = MusicManager.class;
    private static DianeOggPlayer CURRENT_MUSIC;

    public static void playMusic(final String filename) {
	    CURRENT_MUSIC = DianeOggPlayer.loadLoopedResource(
		    MusicManager.LOAD_CLASS.getResource(MusicManager.LOAD_PATH + filename.toLowerCase() + ".ogg"));
	    CURRENT_MUSIC.start();
    }

    public static void stopMusic() {
	DianeOggPlayer.stopPlaying();
    }

    public static boolean isMusicPlaying() {
	return CURRENT_MUSIC != null && CURRENT_MUSIC.isPlaying();
    }
}