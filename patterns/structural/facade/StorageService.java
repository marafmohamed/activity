package patterns.structural.facade;

import models.Content;

class StorageService {
    public void store(Content content, String location) {
        System.out.println("Storing: " + content.getName());
        System.out.println("  Location: " + location);
        System.out.println("  Size: " + content.getSize() / (1024 * 1024) + "MB");
    }
}
