/*  BrainMaze: A Maze-Solving Game
Copyright (C) 2008-2012 Eric Ahnell

Any questions should be directed to the author via email at: products@puttysoftware.com
 */
package com.puttysoftware.brainmaze.resourcemanagers;

import java.io.IOException;

import org.retropipes.diane.asset.music.DianeMusicPlayer;

import com.puttysoftware.brainmaze.BrainMaze;

public class MusicManager {
    private static final String DEFAULT_LOAD_PATH = "/com/puttysoftware/brainmaze/resources/music/";
    private static String LOAD_PATH = MusicManager.DEFAULT_LOAD_PATH;
    private static Class<?> LOAD_CLASS = MusicManager.class;

    public static void playMusic(final String filename) {
	try {
	    DianeMusicPlayer.playSource(
		    MusicManager.LOAD_CLASS.getResource(MusicManager.LOAD_PATH + filename.toLowerCase() + ".ogg"));
	} catch (IOException e) {
	    BrainMaze.logError(e);
	}
    }

    public static void stopMusic() {
	DianeMusicPlayer.stopPlaying();
    }

    public static boolean isMusicPlaying() {
	return DianeMusicPlayer.isPlaying();
    }
}