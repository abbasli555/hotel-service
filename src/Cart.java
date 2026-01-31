public class Cart {
    private Product[] products = new Product[5];
    public int count = 0;



    public void addProduct(Product product){
        if (count < 5){
            products[count] = product;
        }
        else System.out.println("Sebet doludur");
    }

    public double calculateTotalPrice(){
        double sum = 0;
        for (int i = 0; i < count; i++){
            sum += products[i].getPrice();
        }
        return sum;
    }

    public void printCart(){
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++){
            sb.append(products[i].getName()).append("\n");
        }
        System.out.println(sb.toString());
    }
}