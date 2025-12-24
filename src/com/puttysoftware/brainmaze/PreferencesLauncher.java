package com.puttysoftware.brainmaze;

import java.awt.desktop.PreferencesEvent;
import java.awt.desktop.PreferencesHandler;

import com.puttysoftware.brainmaze.prefs.PreferencesManager;

public class PreferencesLauncher implements PreferencesHandler {
    @Override
    public void handlePreferences(PreferencesEvent e) {
	PreferencesManager.showPrefs();
    }
}
