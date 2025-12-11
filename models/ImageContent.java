package models;

public class ImageContent extends Content {
    private int width;
    private int height;
    
    public ImageContent(String name, int duration, long size, int width, int height) {
        super(name, duration, size);
        this.width = width;
        this.height = height;
    }
    
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    
    @Override
    public String getType() { return "IMAGE"; }
    
    @Override
    public String getSpecificInfo() {
        return "Dimensions: " + width + "x" + height;
    }
    
    @Override
    public ImageContent clone() {
        return (ImageContent) super.clone();
    }
}
