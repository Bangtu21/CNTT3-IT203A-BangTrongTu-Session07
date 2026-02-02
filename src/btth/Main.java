package btth;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student(1, "Bàng Trọng Tú");
        Student s2 = new Student(2, "Đàm Thế Huy");
        Student s3 = new Student(3, "Nguyễn Anh Tuân");
        Student s4 = new Student(4, "Sầm Ngọc Long");

        s1.displayInfor();
        s2.displayInfor();
        s3.displayInfor();
        s4.displayInfor();
        Student.showTotalStudent();
    }
}
