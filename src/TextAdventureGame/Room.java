package TextAdventureGame;
import java.util.Map;
import java.util.HashMap;
import java.util.Set;

public class Room {
    private String name;
    private String description;
    private Map<String, Room> exits = new HashMap<>();
    private boolean hasKey;

    public Room(String name, String description, boolean hasKey){
        this.name = name;
        this.description = description;
        this.hasKey = hasKey;
    }

    public void addExit(String direction, Room room){
        exits.put(direction, room);
    }

    public Room getExit(String direction){
        return exits.get(direction);
        
    }

    public Set<String> getExitDirections(){
        return exits.keySet();
    }

    public String getName(){
        return name;
    }

    public String getDescription(){
        return description;
    }

    public boolean hasKey(){
        return hasKey;
    }

    public void removeKey(){
        hasKey = false;
    }
}
