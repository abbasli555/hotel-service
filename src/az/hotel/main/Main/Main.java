import az.hotel.model.guest.Guest;
import az.hotel.model.room.Room;
import az.hotel.service.HotelService.HotelService;

public class Main {
    static void main(String[] args) {
        Room room1 = new Room(1, "Single", 150,true);
        Room room2 = new Room(2,"Suite", 200, true);
        Room room3 = new Room(3, "Double", 130, true);

        Guest guest = new Guest(123,"ali");

        HotelService hotelService = new HotelService(3);

        hotelService.addRooms(room1);
        hotelService.addRooms(room2);
        hotelService.addRooms(room3);

        guest.reserveRoom(room1);
        guest.reserveRoom(room2);
        guest.reserveRoom(room3);

        guest.printReservedRoomms();
        hotelService.listAvailableRooms();

    }
}