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
    public static class Builder {
        private Project project;
        
        public Builder(String name, String type) {
            project = new Project();
            project.name = name;
            project.type = type;
        }
        
        public Builder addStep(ProjectStep step) {
            project.steps.add(step);
            return this;
        }
        
        public Builder addParticipant(Participant participant) {
            project.participants.add(participant);
            return this;
        }
        
        public Builder addContent(Content content) {
            project.contents.add(content);
            return this;
        }
        
        public Builder addParticipants(List<Participant> participants) {
            project.participants.addAll(participants);
            return this;
        }
        
        public Builder addContents(List<Content> contents) {
            project.contents.addAll(contents);
            return this;
        }
        
        public Project build() {
            System.out.println("Built project: " + project.name);
            return project;
        }
    }
}
