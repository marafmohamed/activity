// Abstract base class for all content types (Prototype pattern)
public abstract class Content implements Cloneable {
    protected String name;
    protected double duration; // in seconds
    protected long size; // in bytes
    
    public Content(String name, double duration, long size) {
        this.name = name;
        this.duration = duration;
        this.size = size;
    }
    
    public abstract String getType();
    public abstract void displayInfo();
    
    // Prototype pattern: clone method for copying objects
    @Override
    public Content clone() {
        try {
            return (Content) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Clone not supported", e);
        }
    }
    
    // Getters
    public String getName() { return name; }
    public double getDuration() { return duration; }
    public long getSize() { return size; }
}
