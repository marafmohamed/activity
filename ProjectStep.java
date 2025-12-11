import java.util.*;

// Composite pattern: Component for project steps
public class ProjectStep {
    private String name;
    private String phase; // Pre-Production, Shooting, Post-Production
    private List<Participant> participants;
    private List<Content> contents;
    private List<String> tools;
    
    public ProjectStep(String name, String phase) {
        this.name = name;
        this.phase = phase;
        this.participants = new ArrayList<>();
        this.contents = new ArrayList<>();
        this.tools = new ArrayList<>();
    }
    
    public void addParticipant(Participant participant) {
        participants.add(participant);
    }
    
    public void addContent(Content content) {
        contents.add(content);
    }
    
    public void addTool(String tool) {
        tools.add(tool);
    }
    
    public void display() {
        System.out.println("\n  Step: " + name + " [" + phase + "]");
        if (!participants.isEmpty()) {
            System.out.println("    Participants: " + participants);
        }
        if (!tools.isEmpty()) {
            System.out.println("    Tools: " + tools);
        }
        if (!contents.isEmpty()) {
            System.out.println("    Contents:");
            for (Content content : contents) {
                System.out.print("      ");
                content.displayInfo();
            }
        }
    }
    
    public String getName() { return name; }
    public String getPhase() { return phase; }
}
