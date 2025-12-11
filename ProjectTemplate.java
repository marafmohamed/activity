// Project template using Builder pattern for easy project creation
public class ProjectTemplate {
    
    public static Project.Builder createDocumentaryTemplate(String projectName) {
        return new Project.Builder(projectName, "Documentary")
            .addPreProductionStep("Research and Planning")
            .addPreProductionStep("Script Writing")
            .addShootingStep("Location Shooting")
            .addShootingStep("Interview Recording")
            .addPostProductionStep("Video Editing")
            .addPostProductionStep("Audio Mixing")
            .addPostProductionStep("Color Grading");
    }
    
    public static Project.Builder createMusicVideoTemplate(String projectName) {
        return new Project.Builder(projectName, "Music Video")
            .addPreProductionStep("Concept Development")
            .addPreProductionStep("Storyboard Creation")
            .addShootingStep("Studio Shooting")
            .addPostProductionStep("Video Editing")
            .addPostProductionStep("Special Effects")
            .addPostProductionStep("Final Review");
    }
    
    public static Project.Builder createPodcastTemplate(String projectName) {
        return new Project.Builder(projectName, "Podcast")
            .addPreProductionStep("Topic Selection")
            .addPreProductionStep("Guest Booking")
            .addShootingStep("Recording Session")
            .addPostProductionStep("Audio Editing")
            .addPostProductionStep("Publishing");
    }
}
