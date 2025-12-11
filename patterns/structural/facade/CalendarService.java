package patterns.structural.facade;

class CalendarService {
    public void schedule(String eventName, String date) {
        System.out.println("Scheduling: " + eventName);
        System.out.println("  Date: " + date);
    }
}
