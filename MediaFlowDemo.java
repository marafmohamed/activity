// Main demonstration of MediaFlow application with all design patterns
public class MediaFlowDemo {
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   MEDIAFLOW APPLICATION DEMONSTRATION");
        System.out.println("========================================\n");
        
        // ===== SINGLETON PATTERN =====
        System.out.println(">>> PATTERN: Singleton - ServiceManager");
        ServiceManager serviceManager = ServiceManager.getInstance();
        ServiceManager serviceManager2 = ServiceManager.getInstance();
        System.out.println("Same instance? " + (serviceManager == serviceManager2));
        System.out.println();
        
        // ===== FACTORY METHOD PATTERN =====
        System.out.println("\n>>> PATTERN: Factory Method - Content Creation");
        ContentFactory videoFactory = ContentFactory.getFactory("video");
        Content video1 = videoFactory.createContent("Intro Scene", 45.5, 15728640, "1920x1080", 30);
        
        ContentFactory audioFactory = ContentFactory.getFactory("audio");
        Content audio1 = audioFactory.createContent("Background Music", 180.0, 5242880, "MP3", 192);
        
        ContentFactory imageFactory = ContentFactory.getFactory("image");
        Content image1 = imageFactory.createContent("Promotional Poster", 0, 2097152, 1920, 1080, "JPEG");
        
        video1.displayInfo();
        audio1.displayInfo();
        image1.displayInfo();
        System.out.println();
        
        // ===== PROTOTYPE PATTERN =====
        System.out.println("\n>>> PATTERN: Prototype - Content Registry");
        ContentPrototypeRegistry registry = new ContentPrototypeRegistry();
        registry.listPrototypes();
        
        // Clone a prototype and customize it
        Content hdVideoPrototype = registry.getPrototype("HD_VIDEO");
        System.out.println("Cloned HD_VIDEO prototype:");
        hdVideoPrototype.displayInfo();
        System.out.println();
        
        // ===== BUILDER PATTERN =====
        System.out.println("\n>>> PATTERN: Builder - Project Construction");
        
        // Create project using builder with custom steps
        Project customProject = new Project.Builder("Documentary: Wildlife", "Documentary")
            .addPreProductionStep("Location Scouting")
            .addPreProductionStep("Equipment Planning")
            .addShootingStep("Field Recording")
            .addPostProductionStep("Editing")
            .build();
        
        // Add participants and content to steps
        customProject.getSteps().get(0).addParticipant(new Participant("John Doe", "Director"));
        customProject.getSteps().get(0).addParticipant(new Participant("Jane Smith", "Producer"));
        customProject.getSteps().get(0).addTool("GPS Mapping Software");
        
        customProject.getSteps().get(2).addParticipant(new Participant("Mike Johnson", "Cameraman"));
        customProject.getSteps().get(2).addContent(video1);
        customProject.getSteps().get(2).addTool("4K Camera");
        customProject.getSteps().get(2).addTool("Drone");
        
        customProject.displayProject();
        
        // Create project using template
        System.out.println("\n>>> PATTERN: Builder - Project Template");
        Project musicVideo = ProjectTemplate.createMusicVideoTemplate("Summer Vibes MV")
            .build();
        
        musicVideo.getSteps().get(0).addParticipant(new Participant("Sarah Lee", "Creative Director"));
        musicVideo.displayProject();
        
        // ===== FACADE PATTERN =====
        System.out.println("\n>>> PATTERN: Facade - Service Integration");
        serviceManager.processContent(video1, "MP4", "/storage/videos/");
        serviceManager.publishContent(video1, "YouTube", "2025-12-15");
        serviceManager.scheduleProduction("Documentary: Wildlife", "2025-12-20", "2026-02-28");
        
        // ===== COMPOSITE PATTERN =====
        System.out.println("\n>>> PATTERN: Composite - Project Steps Hierarchy");
        ProjectStep complexStep = new ProjectStep("Multi-Camera Shoot", "Shooting");
        complexStep.addParticipant(new Participant("Director A", "Main Director"));
        complexStep.addParticipant(new Participant("Director B", "Second Unit"));
        complexStep.addContent(video1);
        complexStep.addContent(audio1);
        complexStep.addTool("Camera Rig 1");
        complexStep.addTool("Camera Rig 2");
        complexStep.display();
        System.out.println();
        
        // ===== BRIDGE & STRATEGY PATTERNS =====
        System.out.println("\n>>> PATTERN: Bridge + Strategy - Publishing Schedule");
        
        // Create platforms (Bridge pattern)
        Platform webPlatform = new WebPlatform();
        Platform mobilePlatform = new MobilePlatform();
        Platform tvPlatform = new SmartTVPlatform();
        
        // Create publishing schedule
        PublishingSchedule schedule = new PublishingSchedule("Q1 2026 Content Release");
        schedule.addPlatform(webPlatform);
        schedule.addPlatform(mobilePlatform);
        schedule.addPlatform(tvPlatform);
        
        // Schedule content with appropriate strategies (Strategy pattern)
        schedule.scheduleContent(video1, new VideoPublishingStrategy());
        schedule.scheduleContent(audio1, new AudioPublishingStrategy());
        schedule.scheduleContent(image1, new ImagePublishingStrategy());
        
        // Execute the schedule
        schedule.executeSchedule();
        
        // ===== DEMONSTRATION SUMMARY =====
        System.out.println("\n========================================");
        System.out.println("   DESIGN PATTERNS DEMONSTRATED:");
        System.out.println("========================================");
        System.out.println("CREATIONAL PATTERNS:");
        System.out.println("  1. Factory Method    - Content creation (Video, Audio, Image)");
        System.out.println("  2. Builder           - Project construction with steps");
        System.out.println("  3. Singleton         - ServiceManager unique instance");
        System.out.println("  4. Prototype         - Content templates cloning");
        System.out.println("\nSTRUCTURAL PATTERNS:");
        System.out.println("  5. Facade            - Unified service interface");
        System.out.println("  6. Bridge            - Platform abstraction");
        System.out.println("  7. Composite         - Project steps hierarchy");
        System.out.println("  8. Strategy          - Publishing strategies per content type");
        System.out.println("\n========================================");
        System.out.println("   MEDIAFLOW DEMO COMPLETE!");
        System.out.println("========================================\n");
    }
}
