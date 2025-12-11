// Bridge pattern: Platform abstraction
public interface Platform {
    void publish(Content content);
    boolean supportsFormat(String format);
    String getPlatformName();
}

class WebPlatform implements Platform {
    @Override
    public void publish(Content content) {
        System.out.println("    Publishing to Web platform: " + content.getName());
    }
    
    @Override
    public boolean supportsFormat(String format) {
        return format.equals("MP4") || format.equals("WEBM") || format.equals("JPEG");
    }
    
    @Override
    public String getPlatformName() {
        return "Web";
    }
}

class MobilePlatform implements Platform {
    @Override
    public void publish(Content content) {
        System.out.println("    Publishing to Mobile platform: " + content.getName());
    }
    
    @Override
    public boolean supportsFormat(String format) {
        return format.equals("MP4") || format.equals("M4A") || format.equals("JPEG");
    }
    
    @Override
    public String getPlatformName() {
        return "Mobile";
    }
}

class SmartTVPlatform implements Platform {
    @Override
    public void publish(Content content) {
        System.out.println("    Publishing to Smart TV platform: " + content.getName());
    }
    
    @Override
    public boolean supportsFormat(String format) {
        return format.equals("MP4") || format.equals("MKV");
    }
    
    @Override
    public String getPlatformName() {
        return "Smart TV";
    }
}
