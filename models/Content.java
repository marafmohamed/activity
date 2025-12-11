package models;

public abstract class Content implements Cloneable {
    protected String name;
    protected int duration;
    protected long size;
    
    public Content(String name, int duration, long size) {
        this.name = name;
        this.duration = duration;
        this.size = size;
    }
    
    public String getName() { return name; }
    public int getDuration() { return duration; }
    public long getSize() { return size; }
    
    @Override
    public Content clone() {
        try {
            return (Content) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}
