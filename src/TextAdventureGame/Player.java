package TextAdventureGame;

public class Player {
    private Room currentRoom;
    private boolean hasKey = false;

    public Player(Room currentRoom){
        this.currentRoom = currentRoom;
    }

    public Room getCurrentRoom(){
        return currentRoom;
    }

    public boolean move(String direction){

        Room nextRoom = currentRoom.getExit(direction);
        if(nextRoom != null){
            currentRoom = nextRoom;
            return true;
        }
        return false;
    }

    public void pickUpKey(){
        hasKey = true;
    }

    public boolean hasKey(){
        return hasKey;
    }
} 
