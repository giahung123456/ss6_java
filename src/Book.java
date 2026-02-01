public class Book {
    public int id;
    public String name;

    public Book(int id, String name) {
        this.id = id;
        this.name = name;
    }
    public void display() {
        System.out.println("ID: " + this.id);
        System.out.println("Name: " + this.name);
    }
    public static void main(String[] args) {
        Book book1 = new Book(1,"a");
        Book book2 = new Book(2,"b");
        book1.display();
        book2.display();
    }
}
