module com.puttysoftware.brainmaze {
    requires java.desktop;
    requires org.retropipes.diane.asset.image;
    requires org.retropipes.diane.asset.music;
    requires org.retropipes.diane.asset.sound;
    requires org.retropipes.diane.edge;
    requires org.retropipes.diane.fileio;
    requires org.retropipes.diane.fileio.utility;
    requires org.retropipes.diane.gui;
    requires org.retropipes.diane.gui.picker;
    requires org.retropipes.diane.help;
    requires org.retropipes.diane.integration;
    requires org.retropipes.diane.internal;
    requires org.retropipes.diane.random;
    requires org.retropipes.diane.storage;

    uses javax.sound.sampled.spi.AudioFileReader;
    uses javax.sound.sampled.spi.FormatConversionProvider;
}