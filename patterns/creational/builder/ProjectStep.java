package patterns.creational.builder;

import models.Participant;
import models.Content;
import java.util.ArrayList;
import java.util.List;

public class ProjectStep {
    private String name;
    private String description;
    private List<Participant> assignedParticipants;
    private List<Content> relatedContents;
    private List<String> tools;
    
    public ProjectStep(String name, String description) {
        this.name = name;
        this.description = description;
        this.assignedParticipants = new ArrayList<>();
        this.relatedContents = new ArrayList<>();
        this.tools = new ArrayList<>();
    }
    
    public void addParticipant(Participant participant) {
        assignedParticipants.add(participant);
    }
    
    public void addContent(Content content) {
        relatedContents.add(content);
    }
    
    public void addTool(String tool) {
        tools.add(tool);
    }
    
    public String getName() { return name; }
    public String getDescription() { return description; }
    
    @Override
    public String toString() {
        return name + " - " + description;
    }
}
