// Audio content with specific attributes
public class AudioContent extends Content {
    private String format; // e.g., "MP3", "WAV", "AAC"
    private int bitrate; // in kbps
    
    public AudioContent(String name, double duration, long size, String format, int bitrate) {
        super(name, duration, size);
        this.format = format;
        this.bitrate = bitrate;
    }
    
    @Override
    public String getType() {
        return "Audio";
    }
    
    @Override
    public void displayInfo() {
        System.out.println("Audio: " + name + " | Duration: " + duration + "s | Size: " + 
                         size + " bytes | Format: " + format + " | Bitrate: " + bitrate + " kbps");
    }
    
    public String getFormat() { return format; }
    public int getBitrate() { return bitrate; }
}
