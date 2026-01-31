package az.hotel.model.room;
public class Room {
    private int roomNumber;
    private String type;
    private double price;
    private boolean available;

    public Room(int roomNumber, String type, double price, boolean available){
        this.roomNumber = roomNumber;
        this.type = type;
        this.price = price;
        this.available = available;
    }

    public void printInfo(){
        System.out.println("Nomre: " + roomNumber);
        System.out.println("Tip: " + type);
        System.out.println("Qiymet: " + price);
        System.out.println("Elcetanliq: " + available);
    }

    public boolean isAvailable(){
        return available;
    }

    public void reserve(){
        if (available){
            available = false;
            System.out.println(roomNumber + "nomreli otaq rezerv edildi");
        }
        else{
            System.out.println(roomNumber + "nomreli otaq artiq rezerv edilib");
        }
    }

}