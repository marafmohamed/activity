package patterns.structural.facade;

import models.Content;

class EncodingService {
    public void encode(Content content, String targetFormat) {
        System.out.println("Encoding: " + content.getName());
        System.out.println("  Format: " + targetFormat);
        System.out.println("  Size: " + content.getSize() / (1024 * 1024) + "MB");
    }
}
