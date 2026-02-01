import java.util.Scanner;

public class User {
    private int id;
    private String username;
    private String password;
    private String email;


    public void setEmail(String email) {
        String regex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

        boolean hopLe = email.matches(regex);
        if(hopLe==true){
            this.email = email;
        }else {
            System.out.println("Invalid email");
            this.email = "";
        }

    }
    public void setPassword(String password) {
        if (password=="") {
            System.out.println("Invalid password");
            this.password = "";
        }else {
            this.password = password;
        }
    }

    public User(int id, String username, String password, String email) {
        this.id = id;
        this.username = username;

        if (password=="") {
            System.out.println("Invalid password");
            this.password = "";
        }else {
            this.password = password;
        }
        String regex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

        boolean hopLe = email.matches(regex);
        if(hopLe==true){
            this.email = email;
        }else {
            System.out.println("Invalid email");
            this.email = "";
        }
    }

    public void display() {
        System.out.println("User " + id + " " + username + " " + email);
    }
    public static void main(String args[]) {
        User user = new User(1,"a","123","a@gmail.com");
        user.display();
    }
}
