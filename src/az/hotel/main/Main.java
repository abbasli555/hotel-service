package az.hotel.main;

import az.hotel.model.Guest;
import az.hotel.model.Room;
import az.hotel.service.HotelService;

public class Main {
    static void main(String[] args) {

        Room room1 = new Room(1, "single", 200, true);
        Room room2 = new Room(2, "double", 305, true);
        Room room3 = new Room(3, "suite", 150, true);

        Guest guest = new Guest(1, "ali");

        HotelService service = new HotelService();
        service.addRomm(room1);
        service.addRomm(room2);
        service.addRomm(room3);

        guest.reservedRoom(room1);
        guest.reservedRoom(room2);
        guest.reservedRoom(room3);

        guest.printReservedRooms();

        service.listAvailableRooms();
    }
}
