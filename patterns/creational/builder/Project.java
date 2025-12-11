package patterns.creational.builder;

import models.Content;
import models.Participant;
import java.util.ArrayList;
import java.util.List;

public class Project {
    private String name;
    private String type;
    private List<ProjectStep> steps;
    private List<Participant> participants;
    private List<Content> contents;
    
    private Project() {
        this.steps = new ArrayList<>();
        this.participants = new ArrayList<>();
        this.contents = new ArrayList<>();
    }
    
    public String getName() { return name; }
    public String getType() { return type; }
    public List<ProjectStep> getSteps() { return steps; }
    public List<Participant> getParticipants() { return participants; }
    public List<Content> getContents() { return contents; }
}
