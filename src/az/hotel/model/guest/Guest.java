package az.hotel.model.guest;

import az.hotel.model.room.Room;

public class Guest {
    private int id;
    private String name;
    private Room[] reservedRooms;
    public int count = 0;

    public Guest(int id, String name){
        this.id = id;
        this.name = name;
        this.reservedRooms = new Room[2];
    }

    public void reserveRoom(Room room){
        if (room.isAvailable()){
            room.reserve();
            reservedRooms[count++] = room;
        }
    }

    public void printReservedRoomms(){
        for (int i = 0; i < count; i++){
            reservedRooms[i].printInfo();
        }
    }
}

