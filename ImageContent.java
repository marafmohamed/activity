// Image content with specific attributes
public class ImageContent extends Content {
    private int width;
    private int height;
    private String format; // e.g., "JPEG", "PNG"
    
    public ImageContent(String name, double duration, long size, int width, int height, String format) {
        super(name, duration, size);
        this.width = width;
        this.height = height;
        this.format = format;
    }
    
    @Override
    public String getType() {
        return "Image";
    }
    
    @Override
    public void displayInfo() {
        System.out.println("Image: " + name + " | Size: " + size + " bytes | Dimensions: " + 
                         width + "x" + height + " | Format: " + format);
    }
    
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public String getFormat() { return format; }
}
