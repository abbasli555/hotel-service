package az.hotel.service.HotelService;

import az.hotel.model.room.Room;

public class HotelService {
    private Room[] rooms;
    static int totalRooms = 0;

    public HotelService(int size){
        rooms = new Room[size];
    }

    public void addRooms(Room room){
        rooms[totalRooms++] = room;
    }

    public void listAvailableRooms(){
        for (int i = 0; i < totalRooms; i++){
            rooms[i].isAvailable();
        }
    }



}