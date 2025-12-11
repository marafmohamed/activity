// Factory Method pattern for creating different content types
public abstract class ContentFactory {
    public abstract Content createContent(String name, double duration, long size, Object... params);
    
    public static ContentFactory getFactory(String type) {
        switch (type.toLowerCase()) {
            case "video":
                return new VideoFactory();
            case "audio":
                return new AudioFactory();
            case "image":
                return new ImageFactory();
            default:
                throw new IllegalArgumentException("Unknown content type: " + type);
        }
    }
}

class VideoFactory extends ContentFactory {
    @Override
    public Content createContent(String name, double duration, long size, Object... params) {
        String resolution = (String) params[0];
        int frameRate = (int) params[1];
        return new VideoContent(name, duration, size, resolution, frameRate);
    }
}

class AudioFactory extends ContentFactory {
    @Override
    public Content createContent(String name, double duration, long size, Object... params) {
        String format = (String) params[0];
        int bitrate = (int) params[1];
        return new AudioContent(name, duration, size, format, bitrate);
    }
}

class ImageFactory extends ContentFactory {
    @Override
    public Content createContent(String name, double duration, long size, Object... params) {
        int width = (int) params[0];
        int height = (int) params[1];
        String format = (String) params[2];
        return new ImageContent(name, duration, size, width, height, format);
    }
}
