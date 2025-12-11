package patterns.structural.facade;

import models.Content;

class StreamingService {
    public void stream(Content content, String platform) {
        System.out.println("Streaming: " + content.getName());
        System.out.println("  Platform: " + platform);
        System.out.println("  Duration: " + content.getDuration() + "s");
    }
}
