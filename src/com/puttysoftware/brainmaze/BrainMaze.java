/*  BrainMaze: A Maze-Solving Game
Copyright (C) 2008-2012 Eric Ahnell

Any questions should be directed to the author via email at: products@puttysoftware.com
 */
package com.puttysoftware.brainmaze;

import org.retropipes.diane.Diane;
import org.retropipes.diane.gui.dialog.CommonDialogs;
import org.retropipes.diane.integration.Integration;

public class BrainMaze {
    // Constants
    private static Application application;
    private static final String PROGRAM_NAME = "BrainMaze";
    private static final String ERROR_MESSAGE = "Perhaps a bug is to blame for this error message.\n"
            + "Include the error log with your bug report.\n"
            + "Email bug reports to: products@puttysoftware.com\n"
            + "Subject: BrainMaze Bug Report";
    private static final String ERROR_TITLE = "BrainMaze Error";

    // Methods
    public static Application getApplication() {
        return BrainMaze.application;
    }

    public static void logError(final Throwable t) {
        CommonDialogs.showErrorDialog(BrainMaze.ERROR_MESSAGE,
                BrainMaze.ERROR_TITLE);
	Diane.handleError(t);
    }

    public static void main(final String[] args) {
        try {
            // Integrate with host platform
            Integration i = Integration.integrate();
            BrainMaze.application = new Application();
            BrainMaze.application.postConstruct();
            BrainMaze.application.playLogoSound();
            BrainMaze.application.getGUIManager().showGUI();
            // Register platform hooks
            i.setAboutHandler(BrainMaze.application.getAboutDialog());
            i.setOpenFileHandler(BrainMaze.application.getMazeManager());
            i.setPreferencesHandler(new PreferencesLauncher());
            i.setQuitHandler(BrainMaze.application.getGUIManager());
            // Set up Common Dialogs
            CommonDialogs.setDefaultTitle(BrainMaze.PROGRAM_NAME);
            CommonDialogs.setIcon(BrainMaze.application.getMicroLogo());
        } catch (final Throwable t) {
            BrainMaze.logError(t);
        }
    }
}
