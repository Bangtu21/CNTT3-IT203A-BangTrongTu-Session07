package btth;

public class Student {
    private int id;
    private String name;

    static int studentCount=0;
    static final String SCHOOL_NAME = "PTIT";

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
        studentCount++;
    }

    //Getter/setter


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

    public static int getStudentCount() {
        return studentCount;
    }
    public static void setStudentCount(int studentCount) {
        Student.studentCount = studentCount;
    }

    // Hiển thị thông tin từng sinh viên
    public void displayInfor(){
        System.out.println("=======================");
        System.out.println("Trường học: "+SCHOOL_NAME);
        System.out.println("ID: "+id);
        System.out.println("Tên: "+name);
        System.out.println("========================");
    }

    // Hiển thị thông tin chung
    public static void showTotalStudent(){
        System.out.println("Tổng số sinh viên: "+studentCount);
    }
}
