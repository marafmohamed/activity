package patterns.creational.factory;

import models.Content;
import models.AudioContent;

public class AudioFactory extends ContentFactory {
    private String format;
    private int bitrate;
    
    public AudioFactory(String format, int bitrate) {
        this.format = format;
        this.bitrate = bitrate;
    }
    
    @Override
    public Content createContent(String name, int duration, long size) {
        return new AudioContent(name, duration, size, format, bitrate);
    }
}
