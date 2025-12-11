import java.util.*;

// Strategy pattern: Different publishing strategies for content types
public interface PublishingStrategy {
    void publish(Content content, List<Platform> platforms);
}

class VideoPublishingStrategy implements PublishingStrategy {
    @Override
    public void publish(Content content, List<Platform> platforms) {
        System.out.println("  [Video Publishing Strategy] Publishing video content");
        for (Platform platform : platforms) {
            if (platform.supportsFormat("MP4")) {
                platform.publish(content);
            } else {
                System.out.println("    Skipping " + platform.getPlatformName() + 
                                 " - format not supported");
            }
        }
    }
}

class AudioPublishingStrategy implements PublishingStrategy {
    @Override
    public void publish(Content content, List<Platform> platforms) {
        System.out.println("  [Audio Publishing Strategy] Publishing audio content");
        for (Platform platform : platforms) {
            if (platform.supportsFormat("M4A") || platform.supportsFormat("MP3")) {
                platform.publish(content);
            } else {
                System.out.println("    Skipping " + platform.getPlatformName() + 
                                 " - audio format not supported");
            }
        }
    }
}

class ImagePublishingStrategy implements PublishingStrategy {
    @Override
    public void publish(Content content, List<Platform> platforms) {
        System.out.println("  [Image Publishing Strategy] Publishing image content");
        for (Platform platform : platforms) {
            if (platform.supportsFormat("JPEG")) {
                platform.publish(content);
            } else {
                System.out.println("    Skipping " + platform.getPlatformName() + 
                                 " - image format not supported");
            }
        }
    }
}
