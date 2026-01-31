public class Product {
    private int id;
    private String name;
    private double price;

    public Product(int id, String name, double price){
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public void printInfo(){
        System.out.println("ID: " + id);
        System.out.println(("AD: " + name));
        System.out.println("Mebleg: " + price);
    }

    public double getPrice(){
        return price;
    }

    public String getName(){
        return name;
    }

}