// Singleton pattern: Ensures only one ServiceManager instance exists
public class ServiceManager {
    private static ServiceManager instance;
    private ServiceFacade serviceFacade;
    
    // Private constructor prevents instantiation from outside
    private ServiceManager() {
        this.serviceFacade = new ServiceFacade();
        System.out.println("[ServiceManager] Singleton instance created");
    }
    
    // Thread-safe singleton instance getter
    public static synchronized ServiceManager getInstance() {
        if (instance == null) {
            instance = new ServiceManager();
        }
        return instance;
    }
    
    public ServiceFacade getServiceFacade() {
        return serviceFacade;
    }
    
    // Convenience methods
    public void processContent(Content content, String format, String location) {
        serviceFacade.processAndStoreContent(content, format, location);
    }
    
    public void publishContent(Content content, String platform, String date) {
        serviceFacade.publishContent(content, platform, date);
    }
    
    public void scheduleProduction(String projectName, String startDate, String endDate) {
        serviceFacade.scheduleProduction(projectName, startDate, endDate);
    }
}
