package patterns.creational.factory;

import models.Content;
import models.VideoContent;

public class VideoFactory extends ContentFactory {
    private String resolution;
    private int fps;
    
    public VideoFactory(String resolution, int fps) {
        this.resolution = resolution;
        this.fps = fps;
    }
    
    @Override
    public Content createContent(String name, int duration, long size) {
        return new VideoContent(name, duration, size, resolution, fps);
    }
}
