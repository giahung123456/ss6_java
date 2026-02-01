public class Employee {
    private int id;
    private String name;
    private float salary;
    public Employee(){
        this.id = 0;
        this.name = "";
        this.salary = 0;
    }
    public Employee(int id, String name){
        this.id = id;
        this.name = name;
        this.salary = 0;
    }
    public Employee(int id, String name, float salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public void display(){
        System.out.println("ID: " + this.id);
        System.out.println("Name: " + this.name);
        System.out.println("Salary: " + this.salary);
    }
    public static void main(String[] args) {
        Employee employee = new Employee();
        employee.display();
        Employee employee1 = new Employee(1,"a");
        employee1.display();
        Employee employee2 = new Employee(2,"b",2000);
        employee2.display();
    }
}
