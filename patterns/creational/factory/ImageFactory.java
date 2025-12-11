package patterns.creational.factory;

import models.Content;
import models.ImageContent;

public class ImageFactory extends ContentFactory {
    private int width;
    private int height;
    
    public ImageFactory(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    @Override
    public Content createContent(String name, int duration, long size) {
        return new ImageContent(name, duration, size, width, height);
    }
}
