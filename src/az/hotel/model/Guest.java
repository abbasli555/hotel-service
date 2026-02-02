package az.hotel.model;

public class Guest {
    private int id;
    private String name;
    private Room[] reservedRooms = new Room[2];
    public int count = 0;

    public Guest(int id, String name){
        this.id = id;
        this.name = name;
    }

    public void reservedRoom(Room room){
        if (room.isAvailable()){
            if (count < 2){
                reservedRooms[count++] = room;
            }
        }
        else{
            System.out.println("Bu otaq movcud deyil");
        }
    }

    public void printReservedRooms(){
        for (int i = 0; i < count; i++){
            reservedRooms[i].printInfo();
        }
    }
}
