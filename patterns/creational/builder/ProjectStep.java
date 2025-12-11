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
}
