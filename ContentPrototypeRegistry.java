// Prototype pattern: Content registry for cloning common configurations
import java.util.*;

public class ContentPrototypeRegistry {
    private Map<String, Content> prototypes;
    
    public ContentPrototypeRegistry() {
        this.prototypes = new HashMap<>();
        initializePrototypes();
    }
    
    private void initializePrototypes() {
        // Common content configurations that can be cloned
        prototypes.put("HD_VIDEO", new VideoContent("Template_HD_Video", 0, 0, "1920x1080", 30));
        prototypes.put("4K_VIDEO", new VideoContent("Template_4K_Video", 0, 0, "3840x2160", 60));
        prototypes.put("HIGH_QUALITY_AUDIO", new AudioContent("Template_Audio", 0, 0, "WAV", 320));
        prototypes.put("PODCAST_AUDIO", new AudioContent("Template_Podcast", 0, 0, "MP3", 128));
        prototypes.put("THUMBNAIL_IMAGE", new ImageContent("Template_Thumbnail", 0, 0, 1280, 720, "JPEG"));
        prototypes.put("HD_IMAGE", new ImageContent("Template_HD_Image", 0, 0, 1920, 1080, "PNG"));
    }
    
    public Content getPrototype(String key) {
        Content prototype = prototypes.get(key);
        if (prototype == null) {
            throw new IllegalArgumentException("Prototype not found: " + key);
        }
        return prototype.clone();
    }
    
    public void registerPrototype(String key, Content prototype) {
        prototypes.put(key, prototype);
    }
    
    public void listPrototypes() {
        System.out.println("\n=== Available Content Prototypes ===");
        for (String key : prototypes.keySet()) {
            System.out.println("  - " + key);
        }
        System.out.println();
    }
}
