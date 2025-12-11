package patterns.creational.factory;

import models.Content;

public abstract class ContentFactory {
    
    public abstract Content createContent(String name, int duration, long size);
    
    public Content produceContent(String name, int duration, long size) {
        Content content = createContent(name, duration, size);
        System.out.println("Created: " + content.getType() + " - " + name);
        return content;
    }
}
