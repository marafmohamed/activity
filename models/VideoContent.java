package models;

public class VideoContent extends Content {
    private String resolution;
    private int fps;
    
    public VideoContent(String name, int duration, long size, String resolution, int fps) {
        super(name, duration, size);
        this.resolution = resolution;
        this.fps = fps;
    }
    
    public String getResolution() { return resolution; }
    public int getFps() { return fps; }
    
    @Override
    public String getType() { return "VIDEO"; }
    
    @Override
    public String getSpecificInfo() {
        return "Resolution: " + resolution + ", FPS: " + fps;
    }
    
    @Override
    public VideoContent clone() {
        return (VideoContent) super.clone();
    }
}
