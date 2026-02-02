package ex04;

public class Main {
    public static void main(String[] args) {
        ClassRoom sv1 = new ClassRoom("Bàng Trọng Tú");
        ClassRoom sv2 = new ClassRoom("Nguyễn Phương Sang");
        ClassRoom sv3 = new ClassRoom("Nông Phương Tùng");
        ClassRoom sv4 = new ClassRoom("Đinh Thẩm Bình");
        ClassRoom sv5 = new ClassRoom("Đàm Thế Huy");

        sv1.addMoney(100000);
        sv2.addMoney(200000);
        sv3.addMoney(250000);
        sv4.addMoney(-120000);
        sv5.addMoney(340000);

        System.out.println("Tổng số tiền trong quỹ: "+ClassRoom.classFund+" VNĐ");
    }
}
