import java.util.*;

// Publishing schedule using Bridge and Strategy patterns
public class PublishingSchedule {
    private String scheduleName;
    private Map<Content, PublishingStrategy> contentStrategies;
    private List<Platform> platforms;
    
    public PublishingSchedule(String scheduleName) {
        this.scheduleName = scheduleName;
        this.contentStrategies = new HashMap<>();
        this.platforms = new ArrayList<>();
    }
    
    public void addPlatform(Platform platform) {
        platforms.add(platform);
    }
    
    public void scheduleContent(Content content, PublishingStrategy strategy) {
        contentStrategies.put(content, strategy);
    }
    
    public void executeSchedule() {
        System.out.println("\n=== Executing Publishing Schedule: " + scheduleName + " ===");
        for (Map.Entry<Content, PublishingStrategy> entry : contentStrategies.entrySet()) {
            Content content = entry.getKey();
            PublishingStrategy strategy = entry.getValue();
            
            System.out.println("\nPublishing: " + content.getName() + " (" + content.getType() + ")");
            strategy.publish(content, platforms);
        }
        System.out.println("\n=== Schedule execution complete ===\n");
    }
}
