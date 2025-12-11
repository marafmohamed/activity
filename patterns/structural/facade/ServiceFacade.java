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
    }
    
    public void encodeContent(Content content, String targetFormat) {
        System.out.println("\nEncoding...");
        if (serviceManager.isEncodingServiceActive()) {
            encodingService.encode(content, targetFormat);
        }
    }
    
    public void streamContent(Content content, String platform) {        if (serviceManager.isStreamingServiceActive()) {
            streamingService.stream(content, platform);
        }
    }
    
    public void storeContent(Content content, String location) {
        if (serviceManager.isStorageServiceActive()) {
            storageService.store(content, location);
        }
    }
    
    public void scheduleEvent(String eventName, String date) {
        if (serviceManager.isCalendarServiceActive()) {
            calendarService.schedule(eventName, date);
        }
    }
    
    public void publishContent(Content content, String platform, String date) {        
        encodeContent(content, "H.264");
        storeContent(content, "Cloud");
        streamContent(content, platform);
        scheduleEvent(content.getName(), date);
        
    }
}
