package models;

public class Participant {
    private String name;
    private String role;
    
    public Participant(String name, String role) {
        this.name = name;
        this.role = role;
    }
    
    public String getName() { return name; }
    public String getRole() { return role; }
    
    @Override
    public String toString() {
        return name + " (" + role + ")";
    }
}
