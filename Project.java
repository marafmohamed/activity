import java.util.*;

// Project class using Composite pattern for steps
public class Project {
    private String name;
    private String type;
    private List<ProjectStep> steps;
    
    private Project(String name, String type) {
        this.name = name;
        this.type = type;
        this.steps = new ArrayList<>();
    }
    
    public void addStep(ProjectStep step) {
        steps.add(step);
    }
    
    public void displayProject() {
        System.out.println("\n=== Project: " + name + " (" + type + ") ===");
        for (ProjectStep step : steps) {
            step.display();
        }
    }
    
    // Builder pattern for constructing complex Project objects
    public static class Builder {
        private String name;
        private String type;
        private List<ProjectStep> steps = new ArrayList<>();
        
        public Builder(String name, String type) {
            this.name = name;
            this.type = type;
        }
        
        public Builder addStep(ProjectStep step) {
            this.steps.add(step);
            return this;
        }
        
        public Builder addPreProductionStep(String stepName) {
            ProjectStep step = new ProjectStep(stepName, "Pre-Production");
            this.steps.add(step);
            return this;
        }
        
        public Builder addShootingStep(String stepName) {
            ProjectStep step = new ProjectStep(stepName, "Shooting");
            this.steps.add(step);
            return this;
        }
        
        public Builder addPostProductionStep(String stepName) {
            ProjectStep step = new ProjectStep(stepName, "Post-Production");
            this.steps.add(step);
            return this;
        }
        
        public Project build() {
            Project project = new Project(name, type);
            project.steps.addAll(this.steps);
            return project;
        }
    }
    
    public String getName() { return name; }
    public String getType() { return type; }
    public List<ProjectStep> getSteps() { return steps; }
}
