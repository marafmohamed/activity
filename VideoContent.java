// Video content with specific attributes
public class VideoContent extends Content {
    private String resolution; // e.g., "1920x1080", "4K"
    private int frameRate;
    
    public VideoContent(String name, double duration, long size, String resolution, int frameRate) {
        super(name, duration, size);
        this.resolution = resolution;
        this.frameRate = frameRate;
    }
    
    @Override
    public String getType() {
        return "Video";
    }
    
    @Override
    public void displayInfo() {
        System.out.println("Video: " + name + " | Duration: " + duration + "s | Size: " + 
                         size + " bytes | Resolution: " + resolution + " | FPS: " + frameRate);
    }
    
    public String getResolution() { return resolution; }
    public int getFrameRate() { return frameRate; }
}
