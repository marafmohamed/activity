package patterns.creational.prototype;

import models.Content;
import java.util.HashMap;
import java.util.Map;

public class ContentPrototypeRegistry {
    private Map<String, Content> prototypes = new HashMap<>();
    
    public void registerPrototype(String key, Content prototype) {
        prototypes.put(key, prototype);
        System.out.println("Registered prototype: " + key);
    }
    
    public Content clonePrototype(String key) {
        Content prototype = prototypes.get(key);
        if (prototype == null) {
            throw new IllegalArgumentException("Prototype not found: " + key);
        }
        return prototype.clone();
    }
    
    public boolean hasPrototype(String key) {
        return prototypes.containsKey(key);
    }
}
