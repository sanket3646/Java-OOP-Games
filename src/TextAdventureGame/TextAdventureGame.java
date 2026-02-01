package TextAdventureGame;
import java.util.Scanner;

public class TextAdventureGame {
    private Player player;
    private Room cell;
    private Room hallway;
    private Room storage;
    private Room exitRoom;

    public TextAdventureGame(){

        cell = new Room("Cell", "A dark dungeon prison.", false);
        storage = new Room("Storage", "You may find something useful here.", true);
        hallway = new Room("Hallway", "The path between rooms.", false);
        exitRoom = new Room("Exit", "Exit", false);

        player = new Player(cell);

        cell.addExit("east", hallway);
        hallway.addExit("west", cell);
        hallway.addExit("south", storage);
        hallway.addExit("east", exitRoom);
        storage.addExit("north", hallway);

    }

    
    
    public void start(){

        Scanner sc = new Scanner(System.in);
        String playerInput;

        do{
            Room currentRoom = player.getCurrentRoom();
            System.out.println("\nCurrent Room : " + currentRoom.getName());
            System.out.println("Description : " + currentRoom.getDescription());

            System.out.println("\nExits : " + currentRoom.getExitDirections());
            System.out.println("\nWhere to go(north, south, east, west)\n");

            if(currentRoom.hasKey()){
                System.out.println("\n There's a key, type 'take' to pickUp: ");
            }
            playerInput = sc.next().toLowerCase();
            if(playerInput.equals("take") && currentRoom.hasKey()){
                player.pickUpKey();
                currentRoom.removeKey();
                System.out.println("Picked Up A Key!");
                continue;
            }

            if(currentRoom == hallway && playerInput.equals("east") && !player.hasKey()){
                System.out.println("The room is locked. Find a key in Storage");
                continue;
            }
            boolean hasMoved = player.move(playerInput);
            if(!hasMoved) System.out.println("Can't go there\n");
        }while(player.getCurrentRoom() != exitRoom);

        System.out.println("\nYou win, you reached the exit\n");
        sc.close();
    }

}
