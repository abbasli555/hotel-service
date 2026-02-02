package az.hotel.service;

import az.hotel.model.Room;

public class HotelService {
    private Room[] rooms = new Room[10];
    static int totalRooms = 0;;

    public void addRomm(Room room){
        rooms[totalRooms++] = room;

        totalRooms++;
    }

    public void listAvailableRooms(){
        for (int i = 0; i < totalRooms; i++){
            if (rooms[i].isAvailable()){
                rooms[i].printInfo();
            }

        }
    }
}
