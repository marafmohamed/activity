package patterns.structural.facade;

import patterns.creational.singleton.ServiceManager;
import models.Content;

public class ServiceFacade {
    private ServiceManager serviceManager;
    private EncodingService encodingService;
    private StreamingService streamingService;
    private StorageService storageService;
    private CalendarService calendarService;
    
    public ServiceFacade() {
        this.serviceManager = ServiceManager.getInstance();
        this.encodingService = new EncodingService();
        this.streamingService = new StreamingService();
        this.storageService = new StorageService();
        this.calendarService = new CalendarService();
        System.out.println("ServiceFacade ready");
    }
    
    public void encodeContent(Content content, String targetFormat) {
        System.out.println("\nEncoding...");
        if (serviceManager.isEncodingServiceActive()) {
            encodingService.encode(content, targetFormat);
        }
    }
    
    public void streamContent(Content content, String platform) {
        System.out.println("\nStreaming...");
        if (serviceManager.isStreamingServiceActive()) {
            streamingService.stream(content, platform);
        }
    }
    
    public void storeContent(Content content, String location) {
        System.out.println("\nStoring...");
        if (serviceManager.isStorageServiceActive()) {
            storageService.store(content, location);
        }
    }
    
    public void scheduleEvent(String eventName, String date) {
        System.out.println("\nScheduling...");
        if (serviceManager.isCalendarServiceActive()) {
            calendarService.schedule(eventName, date);
        }
    }
    
    public void publishContent(Content content, String platform, String date) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("PUBLISHING: " + content.getName());
        System.out.println("=".repeat(50));
        
        encodeContent(content, "H.264");
        storeContent(content, "Cloud");
        streamContent(content, platform);
        scheduleEvent("Release: " + content.getName(), date);
        
        System.out.println("\nPublished!");
    }
}
