package az.hotel.model;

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
        System.out.println("Otaq nomresi : " + roomNumber);
        System.out.println("Tip : " + type);
        System.out.println("Qiymet : " + price);
        System.out.println("Elcatanliq : " + available);
    }

    public boolean isAvailable(){
        return available;
    }

    public void revserve(){
        if (!available){
            System.out.println("Otaq" + roomNumber + "artq doludur");
        }else{
            available = false;
            System.out.println("Otaq" + roomNumber + "rezervasiya olunub");
        }
    }
}
