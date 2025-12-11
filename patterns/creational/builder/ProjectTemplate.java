package patterns.creational.builder;

import models.Participant;

public class ProjectTemplate {
    
    public static Project.Builder createDocumentaryTemplate(String name) {
        Project.Builder builder = new Project.Builder(name, "Documentary");
        
        builder.addStep(new ProjectStep("Research", "Gather information"))
               .addStep(new ProjectStep("Filming", "Capture footage"))
               .addStep(new ProjectStep("Interviews", "Conduct interviews"))
               .addStep(new ProjectStep("Post-Production", "Edit"));\n        
        builder.addParticipant(new Participant("Director", "Lead"))
               .addParticipant(new Participant("Cinematographer", "Camera"))
               .addParticipant(new Participant("Sound Engineer", "Audio"));
        
        System.out.println("Documentary template: " + name);
        return builder;
    }
    
    public static Project.Builder createMusicVideoTemplate(String name) {
        Project.Builder builder = new Project.Builder(name, "Music Video");
        
        builder.addStep(new ProjectStep("Pre-Production", "Planning"))
               .addStep(new ProjectStep("Shooting", "Film scenes"))
               .addStep(new ProjectStep("Post-Production", "Edit"))
               .addStep(new ProjectStep("Color Grading", "Enhance visuals"));
        
        builder.addParticipant(new Participant("Director", "Creative"))
               .addParticipant(new Participant("Choreographer", "Dance"))
               .addParticipant(new Participant("Editor", "Post"));
        
        System.out.println("Music video template: " + name);
        return builder;
    }
    
    public static Project.Builder createPodcastTemplate(String name) {
        Project.Builder builder = new Project.Builder(name, "Podcast");
        
        builder.addStep(new ProjectStep("Planning", "Define topics"))
               .addStep(new ProjectStep("Recording", "Record episode"))
               .addStep(new ProjectStep("Editing", "Edit audio"))
               .addStep(new ProjectStep("Publishing", "Distribute"));
        
        builder.addParticipant(new Participant("Host", "Presenter"))
               .addParticipant(new Participant("Producer", "Manager"))
               .addParticipant(new Participant("Editor", "Audio"));
        
        System.out.println("Podcast template: " + name);
        return builder;
    }
}
