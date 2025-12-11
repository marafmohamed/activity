package patterns.creational.singleton;

public class ServiceManager {
    private static volatile ServiceManager instance;
    
    private boolean encodingServiceActive = false;
    private boolean streamingServiceActive = false;
    private boolean storageServiceActive = false;
    private boolean calendarServiceActive = false;
    
    private ServiceManager() {
        System.out.println("ServiceManager created");
    }
    
    public static ServiceManager getInstance() {
        if (instance == null) {
            synchronized (ServiceManager.class) {
                if (instance == null) {
                    instance = new ServiceManager();
                }
            }
        }
        return instance;
    }
}
