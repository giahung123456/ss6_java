public class Student {
    private int id;
    private String name;
    private int year;
    private int avgScore;
    public Student(int id, String name, int year, int avgScore) {
        this.id = id;
        this.name = name;
        this.year = year;
        this.avgScore = avgScore;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getAvgScore() {
        return avgScore;
    }

    public void setAvgScore(int avgScore) {
        this.avgScore = avgScore;
    }
    public void print(){
        System.out.println("Student ID: " + this.id);
        System.out.println("Student Name: " + this.name);
        System.out.println("Student Year: " + this.year);
        System.out.println("Student Avg Score: " + this.avgScore);
    }
   public static void main(String[] args) {
        Student student = new Student(1, "Jack", 1990, 2);
        Student student2 = new Student(2, "nam", 1980, 3);
        student.print();
        student2.print();
   }
}
