public class Account {
    private String username;
    private String password;
    private String email;

    public Account(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    public void display() {
        System.out.println("Username: " + this.username);
//        System.out.println("Password: " + this.password);
        System.out.println("Email: " + this.email);
    }
    public static void main(String[] args) {
        Account a = new Account("admin", "123", "admin@gmail.com");
        a.setPassword("456");
        a.display();
    }
}
