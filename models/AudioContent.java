package models;

public class AudioContent extends Content {
    private String format;
    private int bitrate;
    
    public AudioContent(String name, int duration, long size, String format, int bitrate) {
        super(name, duration, size);
        this.format = format;
        this.bitrate = bitrate;
    }
    
    public String getFormat() { return format; }
    public int getBitrate() { return bitrate; }
    
    @Override
    public String getType() { return "AUDIO"; }
    
    @Override
    public String getSpecificInfo() {
        return "Format: " + format + ", Bitrate: " + bitrate + "kbps";
    }
    
    @Override
    public AudioContent clone() {
        return (AudioContent) super.clone();
    }
}
