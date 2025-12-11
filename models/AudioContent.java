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
    }
  
