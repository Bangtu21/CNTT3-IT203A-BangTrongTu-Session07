package ex02;

public class Main {
    public static void main(String[] args) {
        // Biến nguyên thủy
        int age = 21;
            // Gán giá trị cho biến khác
        int newAge = age;
            // Thay đổi giá trị
        newAge = 18;

        System.out.println("Tuổi: "+age);
        System.out.println("Tuổi mới: "+newAge);
        System.out.println("==================");


        // Biến tham chiếu
        Infor n1 = new Infor("Bàng Trọng Tú");
        Infor n2 = n1;
        n2.name = "Nguyễn Phương San";
        System.out.println("Tên: "+n1.name);
        System.out.println("Tên mới: "+n2.name);
    }
}
