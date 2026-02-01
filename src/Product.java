public class Product {
    private int id;
    private String name;
    private float price;

    public Product(int id, String name, float price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public void setPrice(float price) {
        if(price < 0) {
            System.out.println("Price cannot be negative");
        }else {
            this.price = price;
        }

    }
    public void display() {
        System.out.println("ID: " + this.id);
        System.out.println("Name: " + this.name);
        System.out.println("Price: " + this.price);
    }
    public static void main(String[] args) {
        Product p1 = new Product(1, "p1", 100);
        p1.display();
        p1.setPrice(200);
        p1.display();
    }
}
