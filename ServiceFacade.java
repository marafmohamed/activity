// Individual services (internal subsystem)
class EncodingService {
    public void encodeContent(Content content, String format) {
        System.out.println("  [Encoding Service] Encoding " + content.getName() + " to format: " + format);
    }
}

class StreamingService {
    public void streamContent(Content content, String platform) {
        System.out.println("  [Streaming Service] Streaming " + content.getName() + " on: " + platform);
    }
}

class StorageService {
    public void storeContent(Content content, String location) {
        System.out.println("  [Storage Service] Storing " + content.getName() + " at: " + location);
    }
    
    public void retrieveContent(String contentName) {
        System.out.println("  [Storage Service] Retrieving: " + contentName);
    }
}

class CalendarService {
    public void scheduleEvent(String eventName, String date) {
        System.out.println("  [Calendar Service] Scheduled '" + eventName + "' for: " + date);
    }
}

// Facade pattern: Unified interface for all services
public class ServiceFacade {
    private EncodingService encodingService;
    private StreamingService streamingService;
    private StorageService storageService;
    private CalendarService calendarService;
    
    public ServiceFacade() {
        this.encodingService = new EncodingService();
        this.streamingService = new StreamingService();
        this.storageService = new StorageService();
        this.calendarService = new CalendarService();
    }
    
    // Simplified methods that hide complexity
    public void processAndStoreContent(Content content, String format, String storageLocation) {
        System.out.println("\n[Service Facade] Processing content: " + content.getName());
        encodingService.encodeContent(content, format);
        storageService.storeContent(content, storageLocation);
        System.out.println("[Service Facade] Content processing complete!\n");
    }
    
    public void publishContent(Content content, String platform, String publishDate) {
        System.out.println("\n[Service Facade] Publishing content: " + content.getName());
        storageService.retrieveContent(content.getName());
        streamingService.streamContent(content, platform);
        calendarService.scheduleEvent("Publish: " + content.getName(), publishDate);
        System.out.println("[Service Facade] Publishing complete!\n");
    }
    
    public void scheduleProduction(String projectName, String startDate, String endDate) {
        System.out.println("\n[Service Facade] Scheduling production for: " + projectName);
        calendarService.scheduleEvent(projectName + " - Start", startDate);
        calendarService.scheduleEvent(projectName + " - End", endDate);
        System.out.println("[Service Facade] Production scheduled!\n");
    }
}
